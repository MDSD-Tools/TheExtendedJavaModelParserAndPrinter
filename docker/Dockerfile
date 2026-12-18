FROM eclipse-temurin:11.0.31_11-jdk-alpine-3.23 AS teastore-build

COPY . /etc/jamopp
WORKDIR /etc/jamopp
RUN apk update &&\
    apk add git &&\
    git submodule init &&\
    git submodule update &&\
    apk del git
WORKDIR /etc/jamopp/jamopp-ext.parent/jamopp-ext.tests/target/src-bulk/TeaStore
RUN cp /etc/jamopp/jamopp-ext.parent/mvnw ./mvnw &&\
    cp -r /etc/jamopp/jamopp-ext.parent/.mvn ./.mvn &&\
    ./mvnw install -Dmaven.test.skip=true &&\
    ./mvnw dependency:copy-dependencies &&\
    rm -r ./.mvn &&\
    rm ./mvnw

FROM jdk-17-src AS build

COPY . /etc/jamopp
WORKDIR /etc/jamopp/jamopp-ext.parent
RUN ./mvnw package -Dmaven.test.skip=true

FROM jdk-17-src

COPY --from=build /etc/jamopp/jamopp-ext.parent/jamopp-ext.tests/target/jamopp-ext.tests-6.0.0-SNAPSHOT.jar /app/jamopp-ext.tests-6.0.0-SNAPSHOT.jar
COPY --from=build /etc/jamopp/jamopp-ext.parent/jamopp-ext.tests/target/dependency /app/dependency/
COPY --from=teastore-build /etc/jamopp/jamopp-ext.parent/jamopp-ext.tests/target/src-bulk/TeaStore /app/jamopp-ext.tests/target/src-bulk/TeaStore/

WORKDIR /app
ENTRYPOINT ["java", "-jar", "/app/jamopp-ext.tests-6.0.0-SNAPSHOT.jar"]

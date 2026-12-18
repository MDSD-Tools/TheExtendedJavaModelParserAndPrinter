mkdir target
docker buildx bake --allow=network.host --allow=fs.read=..
docker run --cpus 4 --memory 16GB --mount type=bind,source=./target,target=/app/jamopp-ext.tests/target/tests/output_performance tools.mdsd/jamopp-ext-performance-tests:6.0.0-SNAPSHOT

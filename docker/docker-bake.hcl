group "default" {
    targets = ["jamopp"]
}

target "jdk-17-src" {
  context = "."
  dockerfile = "jdk-17-src.Dockerfile"
}

target "jamopp" {
  context = "../jamopp-ext.parent"
  dockerfile = "./docker/Dockerfile"
  contexts = {
    jdk-17-src = "target:jdk-17-src"
  }
  network = "host"
  tags = ["tools.mdsd/jamopp-ext-performance-tests:6.0.0-SNAPSHOT"]
}

plugins {
    id("dev.amraleth.javaplus")
    application
}

javaplus {
    compilerJar = rootProject.tasks.named<Jar>("compilerJar").flatMap { it.archiveFile }
}

configurations.configureEach {
    resolutionStrategy.dependencySubstitution {
        substitute(module("dev.amraleth.javaplus:javaplus-runtime")).using(project(":javaplus-runtime"))
    }
}

application {
    mainClass = "dev.amraleth.javaplus.sample.Main"
}
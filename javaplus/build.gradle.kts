plugins {
    id("java")
}

val jdkRoot = layout.projectDirectory.dir("..")

val buildCompiler by tasks.registering(Exec::class) {
    workingDir = jdkRoot.asFile
    commandLine("make", "jdk.compiler")
    inputs.dir(jdkRoot.dir("src/jdk.compiler"))
    outputs.dir(jdkRoot.dir("build/javaplus/jdk/modules/jdk.compiler"))
}

val compilerJar by tasks.registering(Jar::class) {
    from(buildCompiler)
    exclude("module-info.class")
    archiveFileName = "javaplus-javac.jar"
    destinationDirectory = layout.buildDirectory.dir("compiler")
}

allprojects {
    group = "dev.amraleth.javaplus"
    version = "1.0.0"
}

subprojects {
    apply {
        plugin("java")
    }

    repositories {
        mavenCentral()
    }

    java {
        toolchain {
            version = JavaLanguageVersion.of(25)
        }
    }
}
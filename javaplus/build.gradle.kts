plugins {
    id("java")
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
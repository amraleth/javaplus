plugins {
    `java-gradle-plugin`
}

group = "dev.amraleth.javaplus"
version = "1.0-SNAPSHOT"

tasks.withType<JavaCompile>().configureEach {
    options.release = 17
}

gradlePlugin {
    plugins {
        create("javaplus") {
            id = "dev.amraleth.javaplus"
            implementationClass = "dev.amraleth.javaplus.gradle.JavaplusPlugin"
        }
    }
}
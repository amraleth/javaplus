package dev.amraleth.javaplus.gradle;

import org.gradle.api.file.RegularFileProperty;

public abstract class JavaplusExtension {

    public abstract RegularFileProperty getCompilerJar();

}

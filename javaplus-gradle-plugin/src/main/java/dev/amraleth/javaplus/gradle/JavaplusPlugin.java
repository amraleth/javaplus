package dev.amraleth.javaplus.gradle;

import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.internal.project.IProjectFactory;
import org.gradle.api.plugins.JavaPlugin;
import org.gradle.api.plugins.JavaPluginExtension;
import org.gradle.api.tasks.PathSensitivity;
import org.gradle.api.tasks.compile.JavaCompile;
import org.gradle.jvm.toolchain.JavaLanguageVersion;

import java.util.List;

public final class JavaplusPlugin implements Plugin<Project> {

    private static final String RUNTIME = "dev.amraleth.javaplus:javaplus-runtime:25";

    @Override
    public void apply(Project target) {
        target.getPluginManager().apply(JavaPlugin.class);
        JavaplusExtension extension = target.getExtensions().create("javaplus", JavaplusExtension.class);
        target.getExtensions().getByType(JavaPluginExtension.class)
                .getToolchain()
                .getLanguageVersion()
                .convention(JavaLanguageVersion.of(25));

        target.getDependencies().add("implementation", RUNTIME);

        target.getTasks().withType(JavaCompile.class).configureEach(task -> {
            task.getInputs().file(extension.getCompilerJar())
                    .withPropertyName("javapluscompiler")
                    .withPathSensitivity(PathSensitivity.NONE);
            task.getOptions().setFork(true);
            task.getOptions().getForkOptions().getJvmArgumentProviders().add(() -> List.of(
                    "--patch-module=jdk.compiler=" + extension.getCompilerJar().get().getAsFile().getAbsolutePath()
            ));
        });
    }
}

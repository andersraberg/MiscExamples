package se.anders_raberg.gradle_plugins.extended_application;

import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.distribution.plugins.DistributionPlugin;
import org.gradle.api.plugins.ApplicationPlugin;
import org.gradle.api.tasks.TaskProvider;

public class ExtendedApplicationPlugin implements Plugin<Project> {
    public static final String APP_DISTRIBUTION_CONF_NAME = "appDistribution";

    @Override
    public void apply(Project project) {
        project.getPlugins().apply(ApplicationPlugin.class);
        project.getConfigurations().consumable(APP_DISTRIBUTION_CONF_NAME);

        TaskProvider<Task> installDist =
                project.getTasks().named(DistributionPlugin.TASK_INSTALL_NAME);

        project.getArtifacts().add(
                APP_DISTRIBUTION_CONF_NAME,
                project.getLayout().getBuildDirectory().dir("install"),
                artifact -> artifact.builtBy(installDist)
        );

    }
}

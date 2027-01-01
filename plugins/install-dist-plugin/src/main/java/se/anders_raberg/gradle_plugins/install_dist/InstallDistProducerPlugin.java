package se.anders_raberg.gradle_plugins.install_dist;

import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.distribution.plugins.DistributionPlugin;
import org.gradle.api.tasks.TaskProvider;

public class InstallDistProducerPlugin implements Plugin<Project> {
    public static final String INSTALL_DIST_OUTGOING = "installDistOutgoing";

    @Override
    public void apply(Project project) {
        project.getPlugins().apply(DistributionPlugin.class);
        project.getConfigurations().consumable(INSTALL_DIST_OUTGOING);

        TaskProvider<Task> installDist =
                project.getTasks().named(DistributionPlugin.TASK_INSTALL_NAME);

        project.getArtifacts().add(
                INSTALL_DIST_OUTGOING,
                project.getLayout().getBuildDirectory().dir("install"),
                artifact -> artifact.builtBy(installDist)
        );
    }
}

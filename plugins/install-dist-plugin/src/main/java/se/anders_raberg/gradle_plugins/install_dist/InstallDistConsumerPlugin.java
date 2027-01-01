package se.anders_raberg.gradle_plugins.install_dist;

import org.gradle.api.NamedDomainObjectProvider;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.artifacts.DependencyScopeConfiguration;

public class InstallDistConsumerPlugin implements Plugin<Project> {
    private static final String INSTALL_DIST_INCOMING_DEPENDENCIES = "installDistIncomingDependencies";
    private static final String INSTALL_DIST_INCOMING = "installDistIncoming";

    @Override
    public void apply(Project project) {
        NamedDomainObjectProvider<DependencyScopeConfiguration> appDistributionDependencies =
                project.getConfigurations().dependencyScope(INSTALL_DIST_INCOMING_DEPENDENCIES);

        project.getConfigurations().resolvable(INSTALL_DIST_INCOMING, configuration ->
                configuration.extendsFrom(appDistributionDependencies.get())
        );
    }
}

package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabDiscoveredClustersBuilder {

    private Map<String, Object> groups;
    private Map<String, Object> projects;

    private GitLabDiscoveredClustersBuilder() {}

    public static GitLabDiscoveredClustersBuilder builder() {
        return new GitLabDiscoveredClustersBuilder();
    }

    public static GitLabDiscoveredClustersBuilder builder(final GitLabDiscoveredClusters from) {
        return new GitLabDiscoveredClustersBuilder()
                .groups(from.groups())
                .projects(from.projects());
    }

    public GitLabDiscoveredClustersBuilder groups(final Map<String, Object> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabDiscoveredClustersBuilder projects(final Map<String, Object> projects) {
        this.projects = projects;
        return this;
    }

    public GitLabDiscoveredClusters build() {
        return new GitLabDiscoveredClusters(groups, projects);
    }
}

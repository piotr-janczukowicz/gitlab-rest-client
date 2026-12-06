package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabClusterAgent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeployment;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import java.time.Instant;

@Generated
public final class GitLabEnvironmentBuilder {

    private Long id;
    private String name;
    private String slug;
    private String externalUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabEnvironmentTier tier;
    private GitLabBasicProjectDetails project;
    private GitLabDeployment lastDeployment;
    private String state;
    private Instant autoStopAt;
    private GitLabClusterAgent clusterAgent;
    private String kubernetesNamespace;
    private String fluxResourcePath;
    private String description;
    private String autoStopSetting;

    private GitLabEnvironmentBuilder() {}

    public static GitLabEnvironmentBuilder builder() {
        return new GitLabEnvironmentBuilder();
    }

    public static GitLabEnvironmentBuilder builder(final GitLabEnvironment from) {
        return new GitLabEnvironmentBuilder()
                .id(from.id())
                .name(from.name())
                .slug(from.slug())
                .externalUrl(from.externalUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .tier(from.tier())
                .project(from.project())
                .lastDeployment(from.lastDeployment())
                .state(from.state())
                .autoStopAt(from.autoStopAt())
                .clusterAgent(from.clusterAgent())
                .kubernetesNamespace(from.kubernetesNamespace())
                .fluxResourcePath(from.fluxResourcePath())
                .description(from.description())
                .autoStopSetting(from.autoStopSetting());
    }

    public GitLabEnvironmentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEnvironmentBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabEnvironmentBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabEnvironmentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabEnvironmentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabEnvironmentBuilder tier(final GitLabEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabEnvironmentBuilder project(final GitLabBasicProjectDetails project) {
        this.project = project;
        return this;
    }

    public GitLabEnvironmentBuilder lastDeployment(final GitLabDeployment lastDeployment) {
        this.lastDeployment = lastDeployment;
        return this;
    }

    public GitLabEnvironmentBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabEnvironmentBuilder autoStopAt(final Instant autoStopAt) {
        this.autoStopAt = autoStopAt;
        return this;
    }

    public GitLabEnvironmentBuilder clusterAgent(final GitLabClusterAgent clusterAgent) {
        this.clusterAgent = clusterAgent;
        return this;
    }

    public GitLabEnvironmentBuilder kubernetesNamespace(final String kubernetesNamespace) {
        this.kubernetesNamespace = kubernetesNamespace;
        return this;
    }

    public GitLabEnvironmentBuilder fluxResourcePath(final String fluxResourcePath) {
        this.fluxResourcePath = fluxResourcePath;
        return this;
    }

    public GitLabEnvironmentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEnvironmentBuilder autoStopSetting(final String autoStopSetting) {
        this.autoStopSetting = autoStopSetting;
        return this;
    }

    public GitLabEnvironment build() {
        return new GitLabEnvironment(id, name, slug, externalUrl, createdAt, updatedAt, tier, project, lastDeployment, state, autoStopAt, clusterAgent, kubernetesNamespace, fluxResourcePath, description, autoStopSetting);
    }
}

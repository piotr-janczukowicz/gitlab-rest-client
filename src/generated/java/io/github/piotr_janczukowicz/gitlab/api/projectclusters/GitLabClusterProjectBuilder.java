package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPlatformKubernetes;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProviderGcp;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabClusterProjectBuilder {

    private Long id;
    private String name;
    private Instant createdAt;
    private String domain;
    private Boolean enabled;
    private Boolean managed;
    private String providerType;
    private String platformType;
    private String environmentScope;
    private String clusterType;
    private Boolean namespacePerEnvironment;
    private GitLabUserBasic user;
    private GitLabPlatformKubernetes platformKubernetes;
    private GitLabProviderGcp providerGcp;
    private GitLabProjectIdentity managementProject;
    private GitLabBasicProjectDetails project;

    private GitLabClusterProjectBuilder() {}

    public static GitLabClusterProjectBuilder builder() {
        return new GitLabClusterProjectBuilder();
    }

    public static GitLabClusterProjectBuilder builder(final GitLabClusterProject from) {
        return new GitLabClusterProjectBuilder()
                .id(from.id())
                .name(from.name())
                .createdAt(from.createdAt())
                .domain(from.domain())
                .enabled(from.enabled())
                .managed(from.managed())
                .providerType(from.providerType())
                .platformType(from.platformType())
                .environmentScope(from.environmentScope())
                .clusterType(from.clusterType())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .user(from.user())
                .platformKubernetes(from.platformKubernetes())
                .providerGcp(from.providerGcp())
                .managementProject(from.managementProject())
                .project(from.project());
    }

    public GitLabClusterProjectBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterProjectBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabClusterProjectBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabClusterProjectBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabClusterProjectBuilder providerType(final String providerType) {
        this.providerType = providerType;
        return this;
    }

    public GitLabClusterProjectBuilder platformType(final String platformType) {
        this.platformType = platformType;
        return this;
    }

    public GitLabClusterProjectBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabClusterProjectBuilder clusterType(final String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public GitLabClusterProjectBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabClusterProjectBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabClusterProjectBuilder platformKubernetes(final GitLabPlatformKubernetes platformKubernetes) {
        this.platformKubernetes = platformKubernetes;
        return this;
    }

    public GitLabClusterProjectBuilder providerGcp(final GitLabProviderGcp providerGcp) {
        this.providerGcp = providerGcp;
        return this;
    }

    public GitLabClusterProjectBuilder managementProject(final GitLabProjectIdentity managementProject) {
        this.managementProject = managementProject;
        return this;
    }

    public GitLabClusterProjectBuilder project(final GitLabBasicProjectDetails project) {
        this.project = project;
        return this;
    }

    public GitLabClusterProject build() {
        return new GitLabClusterProject(id, name, createdAt, domain, enabled, managed, providerType, platformType, environmentScope, clusterType, namespacePerEnvironment, user, platformKubernetes, providerGcp, managementProject, project);
    }
}

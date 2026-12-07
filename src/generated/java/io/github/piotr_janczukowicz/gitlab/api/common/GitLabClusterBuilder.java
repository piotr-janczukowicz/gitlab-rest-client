package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabClusterBuilder {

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

    private GitLabClusterBuilder() {}

    public static GitLabClusterBuilder builder() {
        return new GitLabClusterBuilder();
    }

    public static GitLabClusterBuilder builder(final GitLabCluster from) {
        return new GitLabClusterBuilder()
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
                .managementProject(from.managementProject());
    }

    public GitLabClusterBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabClusterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabClusterBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabClusterBuilder providerType(final String providerType) {
        this.providerType = providerType;
        return this;
    }

    public GitLabClusterBuilder platformType(final String platformType) {
        this.platformType = platformType;
        return this;
    }

    public GitLabClusterBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabClusterBuilder clusterType(final String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public GitLabClusterBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabClusterBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabClusterBuilder platformKubernetes(final GitLabPlatformKubernetes platformKubernetes) {
        this.platformKubernetes = platformKubernetes;
        return this;
    }

    public GitLabClusterBuilder providerGcp(final GitLabProviderGcp providerGcp) {
        this.providerGcp = providerGcp;
        return this;
    }

    public GitLabClusterBuilder managementProject(final GitLabProjectIdentity managementProject) {
        this.managementProject = managementProject;
        return this;
    }

    public GitLabCluster build() {
        return new GitLabCluster(id, name, createdAt, domain, enabled, managed, providerType, platformType, environmentScope, clusterType, namespacePerEnvironment, user, platformKubernetes, providerGcp, managementProject);
    }
}

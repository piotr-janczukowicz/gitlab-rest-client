package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPlatformKubernetes;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProviderGcp;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabClusterGroupBuilder {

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
    private GitLabBasicGroupDetails group;

    private GitLabClusterGroupBuilder() {}

    public static GitLabClusterGroupBuilder builder() {
        return new GitLabClusterGroupBuilder();
    }

    public static GitLabClusterGroupBuilder builder(final GitLabClusterGroup from) {
        return new GitLabClusterGroupBuilder()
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
                .group(from.group());
    }

    public GitLabClusterGroupBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterGroupBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterGroupBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabClusterGroupBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabClusterGroupBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabClusterGroupBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabClusterGroupBuilder providerType(final String providerType) {
        this.providerType = providerType;
        return this;
    }

    public GitLabClusterGroupBuilder platformType(final String platformType) {
        this.platformType = platformType;
        return this;
    }

    public GitLabClusterGroupBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabClusterGroupBuilder clusterType(final String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public GitLabClusterGroupBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabClusterGroupBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabClusterGroupBuilder platformKubernetes(final GitLabPlatformKubernetes platformKubernetes) {
        this.platformKubernetes = platformKubernetes;
        return this;
    }

    public GitLabClusterGroupBuilder providerGcp(final GitLabProviderGcp providerGcp) {
        this.providerGcp = providerGcp;
        return this;
    }

    public GitLabClusterGroupBuilder managementProject(final GitLabProjectIdentity managementProject) {
        this.managementProject = managementProject;
        return this;
    }

    public GitLabClusterGroupBuilder group(final GitLabBasicGroupDetails group) {
        this.group = group;
        return this;
    }

    public GitLabClusterGroup build() {
        return new GitLabClusterGroup(id, name, createdAt, domain, enabled, managed, providerType, platformType, environmentScope, clusterType, namespacePerEnvironment, user, platformKubernetes, providerGcp, managementProject, group);
    }
}

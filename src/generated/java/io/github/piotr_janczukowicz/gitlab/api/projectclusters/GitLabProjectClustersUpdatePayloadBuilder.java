package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClustersUpdatePayloadBuilder {

    private String name;
    private String domain;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private Long managementProjectId;
    private Boolean enabled;
    private Boolean managed;
    private GitLabProjectClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabProjectClustersUpdatePayloadBuilder() {}

    public static GitLabProjectClustersUpdatePayloadBuilder builder() {
        return new GitLabProjectClustersUpdatePayloadBuilder();
    }

    public static GitLabProjectClustersUpdatePayloadBuilder builder(final GitLabProjectClustersUpdatePayload from) {
        return new GitLabProjectClustersUpdatePayloadBuilder()
                .name(from.name())
                .domain(from.domain())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .managementProjectId(from.managementProjectId())
                .enabled(from.enabled())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabProjectClustersUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabProjectClustersUpdatePayloadBuilder platformKubernetesAttributes(final GitLabProjectClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabProjectClustersUpdatePayload build() {
        return new GitLabProjectClustersUpdatePayload(name, domain, environmentScope, namespacePerEnvironment, managementProjectId, enabled, managed, platformKubernetesAttributes);
    }
}

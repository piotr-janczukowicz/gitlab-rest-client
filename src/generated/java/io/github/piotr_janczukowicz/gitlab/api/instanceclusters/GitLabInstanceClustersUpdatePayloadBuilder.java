package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceClustersUpdatePayloadBuilder {

    private String name;
    private Boolean enabled;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private String domain;
    private Long managementProjectId;
    private Boolean managed;
    private GitLabInstanceClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabInstanceClustersUpdatePayloadBuilder() {}

    public static GitLabInstanceClustersUpdatePayloadBuilder builder() {
        return new GitLabInstanceClustersUpdatePayloadBuilder();
    }

    public static GitLabInstanceClustersUpdatePayloadBuilder builder(final GitLabInstanceClustersUpdatePayload from) {
        return new GitLabInstanceClustersUpdatePayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .domain(from.domain())
                .managementProjectId(from.managementProjectId())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabInstanceClustersUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabInstanceClustersUpdatePayloadBuilder platformKubernetesAttributes(final GitLabInstanceClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabInstanceClustersUpdatePayload build() {
        return new GitLabInstanceClustersUpdatePayload(name, enabled, environmentScope, namespacePerEnvironment, domain, managementProjectId, managed, platformKubernetesAttributes);
    }
}

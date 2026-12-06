package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceClustersAddPayloadBuilder {

    private String name;
    private Boolean enabled;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private String domain;
    private Long managementProjectId;
    private Boolean managed;
    private GitLabInstanceClustersAddPlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabInstanceClustersAddPayloadBuilder() {}

    public static GitLabInstanceClustersAddPayloadBuilder builder() {
        return new GitLabInstanceClustersAddPayloadBuilder();
    }

    public static GitLabInstanceClustersAddPayloadBuilder builder(final GitLabInstanceClustersAddPayload from) {
        return new GitLabInstanceClustersAddPayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .domain(from.domain())
                .managementProjectId(from.managementProjectId())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabInstanceClustersAddPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabInstanceClustersAddPayloadBuilder platformKubernetesAttributes(final GitLabInstanceClustersAddPlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabInstanceClustersAddPayload build() {
        return new GitLabInstanceClustersAddPayload(name, enabled, environmentScope, namespacePerEnvironment, domain, managementProjectId, managed, platformKubernetesAttributes);
    }
}

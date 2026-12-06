package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateClusterPayloadBuilder {

    private String name;
    private Boolean enabled;
    private String domain;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private Long managementProjectId;
    private Boolean managed;
    private GitLabGroupUpdateClusterPlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabGroupUpdateClusterPayloadBuilder() {}

    public static GitLabGroupUpdateClusterPayloadBuilder builder() {
        return new GitLabGroupUpdateClusterPayloadBuilder();
    }

    public static GitLabGroupUpdateClusterPayloadBuilder builder(final GitLabGroupUpdateClusterPayload from) {
        return new GitLabGroupUpdateClusterPayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .domain(from.domain())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .managementProjectId(from.managementProjectId())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabGroupUpdateClusterPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabGroupUpdateClusterPayloadBuilder platformKubernetesAttributes(final GitLabGroupUpdateClusterPlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabGroupUpdateClusterPayload build() {
        return new GitLabGroupUpdateClusterPayload(name, enabled, domain, environmentScope, namespacePerEnvironment, managementProjectId, managed, platformKubernetesAttributes);
    }
}

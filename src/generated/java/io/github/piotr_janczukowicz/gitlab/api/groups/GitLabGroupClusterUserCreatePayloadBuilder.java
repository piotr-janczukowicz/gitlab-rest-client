package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupClusterUserCreatePayloadBuilder {

    private String name;
    private Boolean enabled;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private String domain;
    private Long managementProjectId;
    private Boolean managed;
    private GitLabGroupClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabGroupClusterUserCreatePayloadBuilder() {}

    public static GitLabGroupClusterUserCreatePayloadBuilder builder() {
        return new GitLabGroupClusterUserCreatePayloadBuilder();
    }

    public static GitLabGroupClusterUserCreatePayloadBuilder builder(final GitLabGroupClusterUserCreatePayload from) {
        return new GitLabGroupClusterUserCreatePayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .domain(from.domain())
                .managementProjectId(from.managementProjectId())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabGroupClusterUserCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabGroupClusterUserCreatePayloadBuilder platformKubernetesAttributes(final GitLabGroupClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabGroupClusterUserCreatePayload build() {
        return new GitLabGroupClusterUserCreatePayload(name, enabled, environmentScope, namespacePerEnvironment, domain, managementProjectId, managed, platformKubernetesAttributes);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClusterUserCreatePayloadBuilder {

    private String name;
    private Boolean enabled;
    private String domain;
    private String environmentScope;
    private Boolean namespacePerEnvironment;
    private Long managementProjectId;
    private Boolean managed;
    private GitLabProjectClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes;

    private GitLabProjectClusterUserCreatePayloadBuilder() {}

    public static GitLabProjectClusterUserCreatePayloadBuilder builder() {
        return new GitLabProjectClusterUserCreatePayloadBuilder();
    }

    public static GitLabProjectClusterUserCreatePayloadBuilder builder(final GitLabProjectClusterUserCreatePayload from) {
        return new GitLabProjectClusterUserCreatePayloadBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .domain(from.domain())
                .environmentScope(from.environmentScope())
                .namespacePerEnvironment(from.namespacePerEnvironment())
                .managementProjectId(from.managementProjectId())
                .managed(from.managed())
                .platformKubernetesAttributes(from.platformKubernetesAttributes());
    }

    public GitLabProjectClusterUserCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder namespacePerEnvironment(final Boolean namespacePerEnvironment) {
        this.namespacePerEnvironment = namespacePerEnvironment;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder managementProjectId(final Long managementProjectId) {
        this.managementProjectId = managementProjectId;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder managed(final Boolean managed) {
        this.managed = managed;
        return this;
    }

    public GitLabProjectClusterUserCreatePayloadBuilder platformKubernetesAttributes(final GitLabProjectClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes) {
        this.platformKubernetesAttributes = platformKubernetesAttributes;
        return this;
    }

    public GitLabProjectClusterUserCreatePayload build() {
        return new GitLabProjectClusterUserCreatePayload(name, enabled, domain, environmentScope, namespacePerEnvironment, managementProjectId, managed, platformKubernetesAttributes);
    }
}

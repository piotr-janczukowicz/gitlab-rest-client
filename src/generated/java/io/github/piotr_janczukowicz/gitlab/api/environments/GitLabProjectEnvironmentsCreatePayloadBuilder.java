package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;

@Generated
public final class GitLabProjectEnvironmentsCreatePayloadBuilder {

    private String name;
    private String externalUrl;
    private GitLabEnvironmentTier tier;
    private Long clusterAgentId;
    private String kubernetesNamespace;
    private String fluxResourcePath;
    private String description;
    private GitLabProjectEnvironmentsCreateAutoStopSetting autoStopSetting;

    private GitLabProjectEnvironmentsCreatePayloadBuilder() {}

    public static GitLabProjectEnvironmentsCreatePayloadBuilder builder() {
        return new GitLabProjectEnvironmentsCreatePayloadBuilder();
    }

    public static GitLabProjectEnvironmentsCreatePayloadBuilder builder(final GitLabProjectEnvironmentsCreatePayload from) {
        return new GitLabProjectEnvironmentsCreatePayloadBuilder()
                .name(from.name())
                .externalUrl(from.externalUrl())
                .tier(from.tier())
                .clusterAgentId(from.clusterAgentId())
                .kubernetesNamespace(from.kubernetesNamespace())
                .fluxResourcePath(from.fluxResourcePath())
                .description(from.description())
                .autoStopSetting(from.autoStopSetting());
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder tier(final GitLabEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder clusterAgentId(final Long clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder kubernetesNamespace(final String kubernetesNamespace) {
        this.kubernetesNamespace = kubernetesNamespace;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder fluxResourcePath(final String fluxResourcePath) {
        this.fluxResourcePath = fluxResourcePath;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayloadBuilder autoStopSetting(final GitLabProjectEnvironmentsCreateAutoStopSetting autoStopSetting) {
        this.autoStopSetting = autoStopSetting;
        return this;
    }

    public GitLabProjectEnvironmentsCreatePayload build() {
        return new GitLabProjectEnvironmentsCreatePayload(name, externalUrl, tier, clusterAgentId, kubernetesNamespace, fluxResourcePath, description, autoStopSetting);
    }
}

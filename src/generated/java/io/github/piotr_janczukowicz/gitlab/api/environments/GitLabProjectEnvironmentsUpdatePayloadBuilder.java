package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabProjectEnvironmentsUpdatePayloadBuilder {

    private String externalUrl;
    private GitLabEnvironmentTier tier;
    private OptionalNull<Long> clusterAgentId;
    private OptionalNull<String> kubernetesNamespace;
    private OptionalNull<String> fluxResourcePath;
    private String description;
    private GitLabProjectEnvironmentsUpdateAutoStopSetting autoStopSetting;

    private GitLabProjectEnvironmentsUpdatePayloadBuilder() {}

    public static GitLabProjectEnvironmentsUpdatePayloadBuilder builder() {
        return new GitLabProjectEnvironmentsUpdatePayloadBuilder();
    }

    public static GitLabProjectEnvironmentsUpdatePayloadBuilder builder(final GitLabProjectEnvironmentsUpdatePayload from) {
        return new GitLabProjectEnvironmentsUpdatePayloadBuilder()
                .externalUrl(from.externalUrl())
                .tier(from.tier())
                .clusterAgentId(from.clusterAgentId())
                .kubernetesNamespace(from.kubernetesNamespace())
                .fluxResourcePath(from.fluxResourcePath())
                .description(from.description())
                .autoStopSetting(from.autoStopSetting());
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder tier(final GitLabEnvironmentTier tier) {
        this.tier = tier;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder clusterAgentId(final OptionalNull<Long> clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder kubernetesNamespace(final OptionalNull<String> kubernetesNamespace) {
        this.kubernetesNamespace = kubernetesNamespace;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder fluxResourcePath(final OptionalNull<String> fluxResourcePath) {
        this.fluxResourcePath = fluxResourcePath;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayloadBuilder autoStopSetting(final GitLabProjectEnvironmentsUpdateAutoStopSetting autoStopSetting) {
        this.autoStopSetting = autoStopSetting;
        return this;
    }

    public GitLabProjectEnvironmentsUpdatePayload build() {
        return new GitLabProjectEnvironmentsUpdatePayload(externalUrl, tier, clusterAgentId, kubernetesNamespace, fluxResourcePath, description, autoStopSetting);
    }
}

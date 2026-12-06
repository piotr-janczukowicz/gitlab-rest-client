package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPipelinesEmailPayloadBuilder {

    private String recipients;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private Boolean notifyOnlyDefaultBranch;
    private String branchesToBeNotified;
    private Boolean notifyChildPipelines;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPipelinesEmailPayloadBuilder() {}

    public static GitLabProjectIntegrationsPipelinesEmailPayloadBuilder builder() {
        return new GitLabProjectIntegrationsPipelinesEmailPayloadBuilder();
    }

    public static GitLabProjectIntegrationsPipelinesEmailPayloadBuilder builder(final GitLabProjectIntegrationsPipelinesEmailPayload from) {
        return new GitLabProjectIntegrationsPipelinesEmailPayloadBuilder()
                .recipients(from.recipients())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .notifyOnlyDefaultBranch(from.notifyOnlyDefaultBranch())
                .branchesToBeNotified(from.branchesToBeNotified())
                .notifyChildPipelines(from.notifyChildPipelines())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder notifyOnlyDefaultBranch(final Boolean notifyOnlyDefaultBranch) {
        this.notifyOnlyDefaultBranch = notifyOnlyDefaultBranch;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder notifyChildPipelines(final Boolean notifyChildPipelines) {
        this.notifyChildPipelines = notifyChildPipelines;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailPayload build() {
        return new GitLabProjectIntegrationsPipelinesEmailPayload(recipients, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, notifyOnlyDefaultBranch, branchesToBeNotified, notifyChildPipelines, pipelineEvents, useInheritedSettings);
    }
}

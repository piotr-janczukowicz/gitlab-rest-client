package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsPipelinesEmailPayloadBuilder {

    private String recipients;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private Boolean notifyOnlyDefaultBranch;
    private String branchesToBeNotified;
    private Boolean notifyChildPipelines;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsPipelinesEmailPayloadBuilder() {}

    public static GitLabGroupIntegrationsPipelinesEmailPayloadBuilder builder() {
        return new GitLabGroupIntegrationsPipelinesEmailPayloadBuilder();
    }

    public static GitLabGroupIntegrationsPipelinesEmailPayloadBuilder builder(final GitLabGroupIntegrationsPipelinesEmailPayload from) {
        return new GitLabGroupIntegrationsPipelinesEmailPayloadBuilder()
                .recipients(from.recipients())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .notifyOnlyDefaultBranch(from.notifyOnlyDefaultBranch())
                .branchesToBeNotified(from.branchesToBeNotified())
                .notifyChildPipelines(from.notifyChildPipelines())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder notifyOnlyDefaultBranch(final Boolean notifyOnlyDefaultBranch) {
        this.notifyOnlyDefaultBranch = notifyOnlyDefaultBranch;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder notifyChildPipelines(final Boolean notifyChildPipelines) {
        this.notifyChildPipelines = notifyChildPipelines;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsPipelinesEmailPayload build() {
        return new GitLabGroupIntegrationsPipelinesEmailPayload(recipients, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, notifyOnlyDefaultBranch, branchesToBeNotified, notifyChildPipelines, pipelineEvents, useInheritedSettings);
    }
}

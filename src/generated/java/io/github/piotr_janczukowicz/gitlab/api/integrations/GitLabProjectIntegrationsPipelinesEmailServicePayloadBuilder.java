package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder {

    private String recipients;
    private Boolean notifyOnlyBrokenPipelines;
    private Boolean notifyOnlyWhenPipelineStatusChanges;
    private Boolean notifyOnlyDefaultBranch;
    private String branchesToBeNotified;
    private Boolean notifyChildPipelines;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder builder(final GitLabProjectIntegrationsPipelinesEmailServicePayload from) {
        return new GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder()
                .recipients(from.recipients())
                .notifyOnlyBrokenPipelines(from.notifyOnlyBrokenPipelines())
                .notifyOnlyWhenPipelineStatusChanges(from.notifyOnlyWhenPipelineStatusChanges())
                .notifyOnlyDefaultBranch(from.notifyOnlyDefaultBranch())
                .branchesToBeNotified(from.branchesToBeNotified())
                .notifyChildPipelines(from.notifyChildPipelines())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder notifyOnlyBrokenPipelines(final Boolean notifyOnlyBrokenPipelines) {
        this.notifyOnlyBrokenPipelines = notifyOnlyBrokenPipelines;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder notifyOnlyWhenPipelineStatusChanges(final Boolean notifyOnlyWhenPipelineStatusChanges) {
        this.notifyOnlyWhenPipelineStatusChanges = notifyOnlyWhenPipelineStatusChanges;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder notifyOnlyDefaultBranch(final Boolean notifyOnlyDefaultBranch) {
        this.notifyOnlyDefaultBranch = notifyOnlyDefaultBranch;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder branchesToBeNotified(final String branchesToBeNotified) {
        this.branchesToBeNotified = branchesToBeNotified;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder notifyChildPipelines(final Boolean notifyChildPipelines) {
        this.notifyChildPipelines = notifyChildPipelines;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPipelinesEmailServicePayload build() {
        return new GitLabProjectIntegrationsPipelinesEmailServicePayload(recipients, notifyOnlyBrokenPipelines, notifyOnlyWhenPipelineStatusChanges, notifyOnlyDefaultBranch, branchesToBeNotified, notifyChildPipelines, pipelineEvents, useInheritedSettings);
    }
}

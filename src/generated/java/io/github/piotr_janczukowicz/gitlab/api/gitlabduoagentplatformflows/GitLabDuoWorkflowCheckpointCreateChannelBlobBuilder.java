package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder {

    private String channel;
    private String version;
    private String writeType;
    private GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction stepAction;
    private String data;

    private GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder() {}

    public static GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder() {
        return new GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder();
    }

    public static GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder(final GitLabDuoWorkflowCheckpointCreateChannelBlob from) {
        return new GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder()
                .channel(from.channel())
                .version(from.version())
                .writeType(from.writeType())
                .stepAction(from.stepAction())
                .data(from.data());
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder writeType(final String writeType) {
        this.writeType = writeType;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder stepAction(final GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction stepAction) {
        this.stepAction = stepAction;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder data(final String data) {
        this.data = data;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreateChannelBlob build() {
        return new GitLabDuoWorkflowCheckpointCreateChannelBlob(channel, version, writeType, stepAction, data);
    }
}

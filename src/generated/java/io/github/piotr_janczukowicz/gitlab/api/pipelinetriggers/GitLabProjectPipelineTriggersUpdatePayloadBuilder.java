package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineTriggersUpdatePayloadBuilder {

    private String description;

    private GitLabProjectPipelineTriggersUpdatePayloadBuilder() {}

    public static GitLabProjectPipelineTriggersUpdatePayloadBuilder builder() {
        return new GitLabProjectPipelineTriggersUpdatePayloadBuilder();
    }

    public static GitLabProjectPipelineTriggersUpdatePayloadBuilder builder(final GitLabProjectPipelineTriggersUpdatePayload from) {
        return new GitLabProjectPipelineTriggersUpdatePayloadBuilder()
                .description(from.description());
    }

    public GitLabProjectPipelineTriggersUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectPipelineTriggersUpdatePayload build() {
        return new GitLabProjectPipelineTriggersUpdatePayload(description);
    }
}

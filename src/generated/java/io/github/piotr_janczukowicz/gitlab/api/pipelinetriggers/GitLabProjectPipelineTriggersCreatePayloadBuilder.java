package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectPipelineTriggersCreatePayloadBuilder {

    private String description;
    private Instant expiresAt;

    private GitLabProjectPipelineTriggersCreatePayloadBuilder() {}

    public static GitLabProjectPipelineTriggersCreatePayloadBuilder builder() {
        return new GitLabProjectPipelineTriggersCreatePayloadBuilder();
    }

    public static GitLabProjectPipelineTriggersCreatePayloadBuilder builder(final GitLabProjectPipelineTriggersCreatePayload from) {
        return new GitLabProjectPipelineTriggersCreatePayloadBuilder()
                .description(from.description())
                .expiresAt(from.expiresAt());
    }

    public GitLabProjectPipelineTriggersCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectPipelineTriggersCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectPipelineTriggersCreatePayload build() {
        return new GitLabProjectPipelineTriggersCreatePayload(description, expiresAt);
    }
}

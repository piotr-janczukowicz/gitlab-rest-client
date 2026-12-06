package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;
    private GitLabProjectUpdateMlMlflowApiMlflowRunStatus status;
    private Instant endTime;

    private GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectUpdateMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId())
                .status(from.status())
                .endTime(from.endTime());
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder status(final GitLabProjectUpdateMlMlflowApiMlflowRunStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabProjectUpdateMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectUpdateMlMlflowApiMlflowRunPayload(runId, status, endTime);
    }
}

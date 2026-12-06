package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;

    private GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectDeleteMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId());
    }

    public GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectDeleteMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectDeleteMlMlflowApiMlflowRunPayload(runId);
    }
}

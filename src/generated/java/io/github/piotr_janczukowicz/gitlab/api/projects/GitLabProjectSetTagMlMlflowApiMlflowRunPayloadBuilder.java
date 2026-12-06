package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;
    private String key;
    private String value;

    private GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectSetTagMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId())
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectSetTagMlMlflowApiMlflowRunPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectSetTagMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectSetTagMlMlflowApiMlflowRunPayload(runId, key, value);
    }
}

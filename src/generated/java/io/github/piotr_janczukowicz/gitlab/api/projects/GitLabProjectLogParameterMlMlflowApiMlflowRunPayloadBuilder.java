package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder {

    private String runId;
    private String key;
    private String value;

    private GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectLogParameterMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder()
                .runId(from.runId())
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLogParameterMlMlflowApiMlflowRunPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLogParameterMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectLogParameterMlMlflowApiMlflowRunPayload(runId, key, value);
    }
}

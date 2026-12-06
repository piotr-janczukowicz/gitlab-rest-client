package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder {

    private String key;
    private String value;

    private GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder() {}

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder builder() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder builder(final GitLabProjectLogBatchMlMlflowApiMlflowRunParam from) {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunParamBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunParam build() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunParam(key, value);
    }
}

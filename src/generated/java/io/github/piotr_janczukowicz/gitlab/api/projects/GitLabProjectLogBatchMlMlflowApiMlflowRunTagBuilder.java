package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder {

    private String key;
    private String value;

    private GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder() {}

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder builder() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder();
    }

    public static GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder builder(final GitLabProjectLogBatchMlMlflowApiMlflowRunTag from) {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunTagBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLogBatchMlMlflowApiMlflowRunTag build() {
        return new GitLabProjectLogBatchMlMlflowApiMlflowRunTag(key, value);
    }
}

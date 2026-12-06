package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder {

    private String key;
    private String value;

    private GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowRunTag from) {
        return new GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunTag build() {
        return new GitLabProjectCreateMlMlflowApiMlflowRunTag(key, value);
    }
}

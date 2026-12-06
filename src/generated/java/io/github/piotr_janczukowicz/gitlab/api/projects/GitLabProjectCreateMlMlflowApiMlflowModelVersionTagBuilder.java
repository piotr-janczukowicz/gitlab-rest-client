package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder {

    private String key;
    private String value;

    private GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowModelVersionTag from) {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionTagBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowModelVersionTag build() {
        return new GitLabProjectCreateMlMlflowApiMlflowModelVersionTag(key, value);
    }
}

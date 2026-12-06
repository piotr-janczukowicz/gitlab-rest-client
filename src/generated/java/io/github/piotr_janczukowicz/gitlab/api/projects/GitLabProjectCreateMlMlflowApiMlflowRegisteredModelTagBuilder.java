package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder {

    private String key;
    private String value;

    private GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag from) {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTagBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag build() {
        return new GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag(key, value);
    }
}

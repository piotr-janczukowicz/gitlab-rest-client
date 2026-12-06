package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder {

    private String key;
    private String value;

    private GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowExperimentTag from) {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentTagBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowExperimentTag build() {
        return new GitLabProjectCreateMlMlflowApiMlflowExperimentTag(key, value);
    }
}

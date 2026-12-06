package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder {

    private String experimentId;

    private GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder()
                .experimentId(from.experimentId());
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter(experimentId);
    }
}

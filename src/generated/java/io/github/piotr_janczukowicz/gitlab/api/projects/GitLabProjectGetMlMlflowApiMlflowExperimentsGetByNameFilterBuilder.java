package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder {

    private String experimentName;

    private GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder()
                .experimentName(from.experimentName());
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilterBuilder experimentName(final String experimentName) {
        this.experimentName = experimentName;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsGetByNameFilter(experimentName);
    }
}

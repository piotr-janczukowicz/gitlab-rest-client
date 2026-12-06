package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder {

    private Integer maxResults;
    private String pageToken;

    private GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder()
                .maxResults(from.maxResults())
                .pageToken(from.pageToken());
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsListFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowExperimentsListFilter(maxResults, pageToken);
    }
}

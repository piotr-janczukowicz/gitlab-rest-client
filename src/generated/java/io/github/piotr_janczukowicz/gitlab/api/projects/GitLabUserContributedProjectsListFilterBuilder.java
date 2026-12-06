package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserContributedProjectsListFilterBuilder {

    private GitLabUserContributedProjectsListOrderBy orderBy;
    private GitLabUserContributedProjectsListSort sort;
    private Boolean simple;

    private GitLabUserContributedProjectsListFilterBuilder() {}

    public static GitLabUserContributedProjectsListFilterBuilder builder() {
        return new GitLabUserContributedProjectsListFilterBuilder();
    }

    public static GitLabUserContributedProjectsListFilterBuilder builder(final GitLabUserContributedProjectsListFilter from) {
        return new GitLabUserContributedProjectsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .simple(from.simple());
    }

    public GitLabUserContributedProjectsListFilterBuilder orderBy(final GitLabUserContributedProjectsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabUserContributedProjectsListFilterBuilder sort(final GitLabUserContributedProjectsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserContributedProjectsListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabUserContributedProjectsListFilter build() {
        return new GitLabUserContributedProjectsListFilter(orderBy, sort, simple);
    }
}

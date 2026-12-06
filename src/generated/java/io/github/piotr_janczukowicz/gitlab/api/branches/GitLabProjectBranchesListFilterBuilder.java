package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBranchesListFilterBuilder {

    private String search;
    private String regex;
    private GitLabProjectBranchesListSort sort;
    private String pageToken;

    private GitLabProjectBranchesListFilterBuilder() {}

    public static GitLabProjectBranchesListFilterBuilder builder() {
        return new GitLabProjectBranchesListFilterBuilder();
    }

    public static GitLabProjectBranchesListFilterBuilder builder(final GitLabProjectBranchesListFilter from) {
        return new GitLabProjectBranchesListFilterBuilder()
                .search(from.search())
                .regex(from.regex())
                .sort(from.sort())
                .pageToken(from.pageToken());
    }

    public GitLabProjectBranchesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectBranchesListFilterBuilder regex(final String regex) {
        this.regex = regex;
        return this;
    }

    public GitLabProjectBranchesListFilterBuilder sort(final GitLabProjectBranchesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectBranchesListFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectBranchesListFilter build() {
        return new GitLabProjectBranchesListFilter(search, regex, sort, pageToken);
    }
}

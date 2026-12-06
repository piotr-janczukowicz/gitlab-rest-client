package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedBranchesListFilterBuilder {

    private String search;

    private GitLabProjectProtectedBranchesListFilterBuilder() {}

    public static GitLabProjectProtectedBranchesListFilterBuilder builder() {
        return new GitLabProjectProtectedBranchesListFilterBuilder();
    }

    public static GitLabProjectProtectedBranchesListFilterBuilder builder(final GitLabProjectProtectedBranchesListFilter from) {
        return new GitLabProjectProtectedBranchesListFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectProtectedBranchesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectProtectedBranchesListFilter build() {
        return new GitLabProjectProtectedBranchesListFilter(search);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLevelProtectedBranchesListFilterBuilder {

    private String search;

    private GitLabGroupLevelProtectedBranchesListFilterBuilder() {}

    public static GitLabGroupLevelProtectedBranchesListFilterBuilder builder() {
        return new GitLabGroupLevelProtectedBranchesListFilterBuilder();
    }

    public static GitLabGroupLevelProtectedBranchesListFilterBuilder builder(final GitLabGroupLevelProtectedBranchesListFilter from) {
        return new GitLabGroupLevelProtectedBranchesListFilterBuilder()
                .search(from.search());
    }

    public GitLabGroupLevelProtectedBranchesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupLevelProtectedBranchesListFilter build() {
        return new GitLabGroupLevelProtectedBranchesListFilter(search);
    }
}

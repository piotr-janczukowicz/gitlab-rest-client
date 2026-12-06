package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeTrainsListByTargetBranchFilterBuilder {

    private GitLabProjectMergeTrainsListByTargetBranchScope scope;
    private GitLabProjectMergeTrainsListByTargetBranchSort sort;

    private GitLabProjectMergeTrainsListByTargetBranchFilterBuilder() {}

    public static GitLabProjectMergeTrainsListByTargetBranchFilterBuilder builder() {
        return new GitLabProjectMergeTrainsListByTargetBranchFilterBuilder();
    }

    public static GitLabProjectMergeTrainsListByTargetBranchFilterBuilder builder(final GitLabProjectMergeTrainsListByTargetBranchFilter from) {
        return new GitLabProjectMergeTrainsListByTargetBranchFilterBuilder()
                .scope(from.scope())
                .sort(from.sort());
    }

    public GitLabProjectMergeTrainsListByTargetBranchFilterBuilder scope(final GitLabProjectMergeTrainsListByTargetBranchScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectMergeTrainsListByTargetBranchFilterBuilder sort(final GitLabProjectMergeTrainsListByTargetBranchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMergeTrainsListByTargetBranchFilter build() {
        return new GitLabProjectMergeTrainsListByTargetBranchFilter(scope, sort);
    }
}

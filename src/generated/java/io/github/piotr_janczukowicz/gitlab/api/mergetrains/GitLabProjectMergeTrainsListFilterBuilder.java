package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeTrainsListFilterBuilder {

    private GitLabProjectMergeTrainsListScope scope;
    private GitLabProjectMergeTrainsListSort sort;

    private GitLabProjectMergeTrainsListFilterBuilder() {}

    public static GitLabProjectMergeTrainsListFilterBuilder builder() {
        return new GitLabProjectMergeTrainsListFilterBuilder();
    }

    public static GitLabProjectMergeTrainsListFilterBuilder builder(final GitLabProjectMergeTrainsListFilter from) {
        return new GitLabProjectMergeTrainsListFilterBuilder()
                .scope(from.scope())
                .sort(from.sort());
    }

    public GitLabProjectMergeTrainsListFilterBuilder scope(final GitLabProjectMergeTrainsListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectMergeTrainsListFilterBuilder sort(final GitLabProjectMergeTrainsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMergeTrainsListFilter build() {
        return new GitLabProjectMergeTrainsListFilter(scope, sort);
    }
}

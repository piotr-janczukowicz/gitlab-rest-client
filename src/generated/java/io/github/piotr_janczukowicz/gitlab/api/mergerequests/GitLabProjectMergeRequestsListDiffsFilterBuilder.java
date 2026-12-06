package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsListDiffsFilterBuilder {

    private Boolean unidiff;

    private GitLabProjectMergeRequestsListDiffsFilterBuilder() {}

    public static GitLabProjectMergeRequestsListDiffsFilterBuilder builder() {
        return new GitLabProjectMergeRequestsListDiffsFilterBuilder();
    }

    public static GitLabProjectMergeRequestsListDiffsFilterBuilder builder(final GitLabProjectMergeRequestsListDiffsFilter from) {
        return new GitLabProjectMergeRequestsListDiffsFilterBuilder()
                .unidiff(from.unidiff());
    }

    public GitLabProjectMergeRequestsListDiffsFilterBuilder unidiff(final Boolean unidiff) {
        this.unidiff = unidiff;
        return this;
    }

    public GitLabProjectMergeRequestsListDiffsFilter build() {
        return new GitLabProjectMergeRequestsListDiffsFilter(unidiff);
    }
}

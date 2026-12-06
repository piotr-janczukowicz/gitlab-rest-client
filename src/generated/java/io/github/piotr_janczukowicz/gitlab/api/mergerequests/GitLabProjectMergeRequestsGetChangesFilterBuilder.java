package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsGetChangesFilterBuilder {

    private Boolean unidiff;

    private GitLabProjectMergeRequestsGetChangesFilterBuilder() {}

    public static GitLabProjectMergeRequestsGetChangesFilterBuilder builder() {
        return new GitLabProjectMergeRequestsGetChangesFilterBuilder();
    }

    public static GitLabProjectMergeRequestsGetChangesFilterBuilder builder(final GitLabProjectMergeRequestsGetChangesFilter from) {
        return new GitLabProjectMergeRequestsGetChangesFilterBuilder()
                .unidiff(from.unidiff());
    }

    public GitLabProjectMergeRequestsGetChangesFilterBuilder unidiff(final Boolean unidiff) {
        this.unidiff = unidiff;
        return this;
    }

    public GitLabProjectMergeRequestsGetChangesFilter build() {
        return new GitLabProjectMergeRequestsGetChangesFilter(unidiff);
    }
}

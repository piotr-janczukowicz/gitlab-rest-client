package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsGetVersionFilterBuilder {

    private Boolean unidiff;

    private GitLabProjectMergeRequestsGetVersionFilterBuilder() {}

    public static GitLabProjectMergeRequestsGetVersionFilterBuilder builder() {
        return new GitLabProjectMergeRequestsGetVersionFilterBuilder();
    }

    public static GitLabProjectMergeRequestsGetVersionFilterBuilder builder(final GitLabProjectMergeRequestsGetVersionFilter from) {
        return new GitLabProjectMergeRequestsGetVersionFilterBuilder()
                .unidiff(from.unidiff());
    }

    public GitLabProjectMergeRequestsGetVersionFilterBuilder unidiff(final Boolean unidiff) {
        this.unidiff = unidiff;
        return this;
    }

    public GitLabProjectMergeRequestsGetVersionFilter build() {
        return new GitLabProjectMergeRequestsGetVersionFilter(unidiff);
    }
}

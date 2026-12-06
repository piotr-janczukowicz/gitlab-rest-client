package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsGetFilterBuilder {

    private Boolean renderHtml;
    private Boolean includeDivergedCommitsCount;
    private Boolean includeRebaseInProgress;

    private GitLabProjectMergeRequestsGetFilterBuilder() {}

    public static GitLabProjectMergeRequestsGetFilterBuilder builder() {
        return new GitLabProjectMergeRequestsGetFilterBuilder();
    }

    public static GitLabProjectMergeRequestsGetFilterBuilder builder(final GitLabProjectMergeRequestsGetFilter from) {
        return new GitLabProjectMergeRequestsGetFilterBuilder()
                .renderHtml(from.renderHtml())
                .includeDivergedCommitsCount(from.includeDivergedCommitsCount())
                .includeRebaseInProgress(from.includeRebaseInProgress());
    }

    public GitLabProjectMergeRequestsGetFilterBuilder renderHtml(final Boolean renderHtml) {
        this.renderHtml = renderHtml;
        return this;
    }

    public GitLabProjectMergeRequestsGetFilterBuilder includeDivergedCommitsCount(final Boolean includeDivergedCommitsCount) {
        this.includeDivergedCommitsCount = includeDivergedCommitsCount;
        return this;
    }

    public GitLabProjectMergeRequestsGetFilterBuilder includeRebaseInProgress(final Boolean includeRebaseInProgress) {
        this.includeRebaseInProgress = includeRebaseInProgress;
        return this;
    }

    public GitLabProjectMergeRequestsGetFilter build() {
        return new GitLabProjectMergeRequestsGetFilter(renderHtml, includeDivergedCommitsCount, includeRebaseInProgress);
    }
}

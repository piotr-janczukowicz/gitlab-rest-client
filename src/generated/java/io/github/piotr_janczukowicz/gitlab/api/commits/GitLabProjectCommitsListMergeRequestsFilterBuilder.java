package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsListMergeRequestsFilterBuilder {

    private String state;

    private GitLabProjectCommitsListMergeRequestsFilterBuilder() {}

    public static GitLabProjectCommitsListMergeRequestsFilterBuilder builder() {
        return new GitLabProjectCommitsListMergeRequestsFilterBuilder();
    }

    public static GitLabProjectCommitsListMergeRequestsFilterBuilder builder(final GitLabProjectCommitsListMergeRequestsFilter from) {
        return new GitLabProjectCommitsListMergeRequestsFilterBuilder()
                .state(from.state());
    }

    public GitLabProjectCommitsListMergeRequestsFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabProjectCommitsListMergeRequestsFilter build() {
        return new GitLabProjectCommitsListMergeRequestsFilter(state);
    }
}

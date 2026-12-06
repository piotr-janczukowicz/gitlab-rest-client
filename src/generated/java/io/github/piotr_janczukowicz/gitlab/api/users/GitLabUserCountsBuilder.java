package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCountsBuilder {

    private Integer mergeRequests;
    private Integer assignedIssues;
    private Integer assignedMergeRequests;
    private Integer reviewRequestedMergeRequests;
    private Integer todos;

    private GitLabUserCountsBuilder() {}

    public static GitLabUserCountsBuilder builder() {
        return new GitLabUserCountsBuilder();
    }

    public static GitLabUserCountsBuilder builder(final GitLabUserCounts from) {
        return new GitLabUserCountsBuilder()
                .mergeRequests(from.mergeRequests())
                .assignedIssues(from.assignedIssues())
                .assignedMergeRequests(from.assignedMergeRequests())
                .reviewRequestedMergeRequests(from.reviewRequestedMergeRequests())
                .todos(from.todos());
    }

    public GitLabUserCountsBuilder mergeRequests(final Integer mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabUserCountsBuilder assignedIssues(final Integer assignedIssues) {
        this.assignedIssues = assignedIssues;
        return this;
    }

    public GitLabUserCountsBuilder assignedMergeRequests(final Integer assignedMergeRequests) {
        this.assignedMergeRequests = assignedMergeRequests;
        return this;
    }

    public GitLabUserCountsBuilder reviewRequestedMergeRequests(final Integer reviewRequestedMergeRequests) {
        this.reviewRequestedMergeRequests = reviewRequestedMergeRequests;
        return this;
    }

    public GitLabUserCountsBuilder todos(final Integer todos) {
        this.todos = todos;
        return this;
    }

    public GitLabUserCounts build() {
        return new GitLabUserCounts(mergeRequests, assignedIssues, assignedMergeRequests, reviewRequestedMergeRequests, todos);
    }
}

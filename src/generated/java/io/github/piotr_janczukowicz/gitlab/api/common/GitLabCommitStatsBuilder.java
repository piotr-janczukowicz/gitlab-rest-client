package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitStatsBuilder {

    private Integer additions;
    private Integer deletions;
    private Integer total;

    private GitLabCommitStatsBuilder() {}

    public static GitLabCommitStatsBuilder builder() {
        return new GitLabCommitStatsBuilder();
    }

    public static GitLabCommitStatsBuilder builder(final GitLabCommitStats from) {
        return new GitLabCommitStatsBuilder()
                .additions(from.additions())
                .deletions(from.deletions())
                .total(from.total());
    }

    public GitLabCommitStatsBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitLabCommitStatsBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitLabCommitStatsBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitLabCommitStats build() {
        return new GitLabCommitStats(additions, deletions, total);
    }
}

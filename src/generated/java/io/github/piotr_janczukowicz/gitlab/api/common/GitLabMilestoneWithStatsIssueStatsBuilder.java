package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMilestoneWithStatsIssueStatsBuilder {

    private Integer total;
    private Integer closed;

    private GitLabMilestoneWithStatsIssueStatsBuilder() {}

    public static GitLabMilestoneWithStatsIssueStatsBuilder builder() {
        return new GitLabMilestoneWithStatsIssueStatsBuilder();
    }

    public static GitLabMilestoneWithStatsIssueStatsBuilder builder(final GitLabMilestoneWithStatsIssueStats from) {
        return new GitLabMilestoneWithStatsIssueStatsBuilder()
                .total(from.total())
                .closed(from.closed());
    }

    public GitLabMilestoneWithStatsIssueStatsBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitLabMilestoneWithStatsIssueStatsBuilder closed(final Integer closed) {
        this.closed = closed;
        return this;
    }

    public GitLabMilestoneWithStatsIssueStats build() {
        return new GitLabMilestoneWithStatsIssueStats(total, closed);
    }
}

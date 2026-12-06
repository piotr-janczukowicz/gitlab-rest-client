package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssuableTimeStatsBuilder {

    private Integer timeEstimate;
    private Integer totalTimeSpent;
    private String humanTimeEstimate;
    private String humanTotalTimeSpent;

    private GitLabIssuableTimeStatsBuilder() {}

    public static GitLabIssuableTimeStatsBuilder builder() {
        return new GitLabIssuableTimeStatsBuilder();
    }

    public static GitLabIssuableTimeStatsBuilder builder(final GitLabIssuableTimeStats from) {
        return new GitLabIssuableTimeStatsBuilder()
                .timeEstimate(from.timeEstimate())
                .totalTimeSpent(from.totalTimeSpent())
                .humanTimeEstimate(from.humanTimeEstimate())
                .humanTotalTimeSpent(from.humanTotalTimeSpent());
    }

    public GitLabIssuableTimeStatsBuilder timeEstimate(final Integer timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabIssuableTimeStatsBuilder totalTimeSpent(final Integer totalTimeSpent) {
        this.totalTimeSpent = totalTimeSpent;
        return this;
    }

    public GitLabIssuableTimeStatsBuilder humanTimeEstimate(final String humanTimeEstimate) {
        this.humanTimeEstimate = humanTimeEstimate;
        return this;
    }

    public GitLabIssuableTimeStatsBuilder humanTotalTimeSpent(final String humanTotalTimeSpent) {
        this.humanTotalTimeSpent = humanTotalTimeSpent;
        return this;
    }

    public GitLabIssuableTimeStats build() {
        return new GitLabIssuableTimeStats(timeEstimate, totalTimeSpent, humanTimeEstimate, humanTotalTimeSpent);
    }
}

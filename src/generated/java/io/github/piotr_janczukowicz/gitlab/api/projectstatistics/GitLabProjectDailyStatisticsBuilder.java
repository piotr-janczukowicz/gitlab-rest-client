package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDailyStatisticsBuilder {

    private GitLabProjectDailyStatisticsFetches fetches;

    private GitLabProjectDailyStatisticsBuilder() {}

    public static GitLabProjectDailyStatisticsBuilder builder() {
        return new GitLabProjectDailyStatisticsBuilder();
    }

    public static GitLabProjectDailyStatisticsBuilder builder(final GitLabProjectDailyStatistics from) {
        return new GitLabProjectDailyStatisticsBuilder()
                .fetches(from.fetches());
    }

    public GitLabProjectDailyStatisticsBuilder fetches(final GitLabProjectDailyStatisticsFetches fetches) {
        this.fetches = fetches;
        return this;
    }

    public GitLabProjectDailyStatistics build() {
        return new GitLabProjectDailyStatistics(fetches);
    }
}

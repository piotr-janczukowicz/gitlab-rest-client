package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDailyStatisticsFetchesBuilder {

    private Integer total;
    private List<GitLabProjectDailyFetches> days;

    private GitLabProjectDailyStatisticsFetchesBuilder() {}

    public static GitLabProjectDailyStatisticsFetchesBuilder builder() {
        return new GitLabProjectDailyStatisticsFetchesBuilder();
    }

    public static GitLabProjectDailyStatisticsFetchesBuilder builder(final GitLabProjectDailyStatisticsFetches from) {
        return new GitLabProjectDailyStatisticsFetchesBuilder()
                .total(from.total())
                .days(from.days());
    }

    public GitLabProjectDailyStatisticsFetchesBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitLabProjectDailyStatisticsFetchesBuilder days(final List<GitLabProjectDailyFetches> days) {
        this.days = days;
        return this;
    }

    public GitLabProjectDailyStatisticsFetches build() {
        return new GitLabProjectDailyStatisticsFetches(total, days);
    }
}

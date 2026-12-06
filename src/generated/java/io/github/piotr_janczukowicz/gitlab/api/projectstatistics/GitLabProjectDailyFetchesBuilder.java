package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectDailyFetchesBuilder {

    private Integer count;
    private LocalDate date;

    private GitLabProjectDailyFetchesBuilder() {}

    public static GitLabProjectDailyFetchesBuilder builder() {
        return new GitLabProjectDailyFetchesBuilder();
    }

    public static GitLabProjectDailyFetchesBuilder builder(final GitLabProjectDailyFetches from) {
        return new GitLabProjectDailyFetchesBuilder()
                .count(from.count())
                .date(from.date());
    }

    public GitLabProjectDailyFetchesBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabProjectDailyFetchesBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitLabProjectDailyFetches build() {
        return new GitLabProjectDailyFetches(count, date);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import java.time.LocalDate;
import java.util.List;

public final class ProjectStatisticsCatalogFixtures {

    private ProjectStatisticsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectDailyFetches projectDailyFetches() {
        return GitLabProjectDailyFetchesBuilder.builder()
                .count(1)
                .date(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectDailyStatistics projectDailyStatistics() {
        return GitLabProjectDailyStatisticsBuilder.builder()
                .fetches(projectDailyStatisticsFetches())
                .build();
    }

    public static GitLabProjectDailyStatisticsFetches projectDailyStatisticsFetches() {
        return GitLabProjectDailyStatisticsFetchesBuilder.builder()
                .total(1)
                .days(List.of(projectDailyFetches()))
                .build();
    }
}

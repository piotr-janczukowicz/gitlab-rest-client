package io.github.piotr_janczukowicz.gitlab.api.projectstatistics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectStatisticsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectDailyFetchesIsCopied() {
        final GitLabProjectDailyFetches fixture = ProjectStatisticsCatalogFixtures.projectDailyFetches();

        assertThat(GitLabProjectDailyFetchesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDailyStatisticsIsCopied() {
        final GitLabProjectDailyStatistics fixture = ProjectStatisticsCatalogFixtures.projectDailyStatistics();

        assertThat(GitLabProjectDailyStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDailyStatisticsFetchesIsCopied() {
        final GitLabProjectDailyStatisticsFetches fixture =
                ProjectStatisticsCatalogFixtures.projectDailyStatisticsFetches();

        assertThat(GitLabProjectDailyStatisticsFetchesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}

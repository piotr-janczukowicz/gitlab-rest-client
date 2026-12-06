package io.github.piotr_janczukowicz.gitlab.api.statistics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class StatisticsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationStatisticsIsCopied() {
        final GitLabApplicationStatistics fixture = StatisticsCatalogFixtures.applicationStatistics();

        assertThat(GitLabApplicationStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}

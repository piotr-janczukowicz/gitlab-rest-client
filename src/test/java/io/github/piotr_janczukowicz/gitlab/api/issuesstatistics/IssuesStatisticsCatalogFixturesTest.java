package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssuesStatisticsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupIssuesStatisticsCallFilterIsCopied() {
        final GitLabGroupIssuesStatisticsCallFilter fixture =
                IssuesStatisticsCatalogFixtures.groupIssuesStatisticsCallFilter();

        assertThat(GitLabGroupIssuesStatisticsCallFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssuesStatisticsCallFilterIsCopied() {
        final GitLabProjectIssuesStatisticsCallFilter fixture =
                IssuesStatisticsCatalogFixtures.projectIssuesStatisticsCallFilter();

        assertThat(GitLabProjectIssuesStatisticsCallFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

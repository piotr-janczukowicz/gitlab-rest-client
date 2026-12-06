package io.github.piotr_janczukowicz.gitlab.api.analytics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AnalyticsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGetIssuesCountFilterIsCopied() {
        final GitLabAnalyticsGetIssuesCountFilter fixture = AnalyticsCatalogFixtures.analyticsGetIssuesCountFilter();

        assertThat(GitLabAnalyticsGetIssuesCountFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGetMergeRequestsCountFilterIsCopied() {
        final GitLabAnalyticsGetMergeRequestsCountFilter fixture =
                AnalyticsCatalogFixtures.analyticsGetMergeRequestsCountFilter();

        assertThat(GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGetNewMembersCountFilterIsCopied() {
        final GitLabAnalyticsGetNewMembersCountFilter fixture =
                AnalyticsCatalogFixtures.analyticsGetNewMembersCountFilter();

        assertThat(GitLabAnalyticsGetNewMembersCountFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGroupActivityIssuesCountIsCopied() {
        final GitLabAnalyticsGroupActivityIssuesCount fixture =
                AnalyticsCatalogFixtures.analyticsGroupActivityIssuesCount();

        assertThat(GitLabAnalyticsGroupActivityIssuesCountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGroupActivityMergeRequestsCountIsCopied() {
        final GitLabAnalyticsGroupActivityMergeRequestsCount fixture =
                AnalyticsCatalogFixtures.analyticsGroupActivityMergeRequestsCount();

        assertThat(GitLabAnalyticsGroupActivityMergeRequestsCountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsGroupActivityNewMembersCountIsCopied() {
        final GitLabAnalyticsGroupActivityNewMembersCount fixture =
                AnalyticsCatalogFixtures.analyticsGroupActivityNewMembersCount();

        assertThat(GitLabAnalyticsGroupActivityNewMembersCountBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

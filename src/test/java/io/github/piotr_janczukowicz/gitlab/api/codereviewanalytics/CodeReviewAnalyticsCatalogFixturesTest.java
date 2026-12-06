package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeReviewAnalyticsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsCodeReviewMergeRequestIsCopied() {
        final GitLabAnalyticsCodeReviewMergeRequest fixture =
                CodeReviewAnalyticsCatalogFixtures.analyticsCodeReviewMergeRequest();

        assertThat(GitLabAnalyticsCodeReviewMergeRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeReviewAnalyticsListFilterIsCopied() {
        final GitLabCodeReviewAnalyticsListFilter fixture =
                CodeReviewAnalyticsCatalogFixtures.codeReviewAnalyticsListFilter();

        assertThat(GitLabCodeReviewAnalyticsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}

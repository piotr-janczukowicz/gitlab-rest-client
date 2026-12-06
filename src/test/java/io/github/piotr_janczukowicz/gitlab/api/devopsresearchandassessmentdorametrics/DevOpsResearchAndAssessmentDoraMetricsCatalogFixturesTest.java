package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DevOpsResearchAndAssessmentDoraMetricsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDoraMetricIsCopied() {
        final GitLabDoraMetric fixture = DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures.doraMetric();

        assertThat(GitLabDoraMetricBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDevOpsResearchAndAssessmentDoraMetricsListFilterIsCopied() {
        final GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter fixture =
                DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures
                        .groupDevOpsResearchAndAssessmentDoraMetricsListFilter();

        assertThat(GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDevOpsResearchAndAssessmentDoraMetricsListFilterIsCopied() {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter fixture =
                DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures
                        .projectDevOpsResearchAndAssessmentDoraMetricsListFilter();

        assertThat(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

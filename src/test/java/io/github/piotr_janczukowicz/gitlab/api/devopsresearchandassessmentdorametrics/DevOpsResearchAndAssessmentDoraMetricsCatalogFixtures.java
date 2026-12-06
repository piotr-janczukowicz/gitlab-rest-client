package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import java.time.LocalDate;
import java.util.List;

public final class DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures {

    private DevOpsResearchAndAssessmentDoraMetricsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDoraMetric doraMetric() {
        return GitLabDoraMetricBuilder.builder()
                .date(LocalDate.parse("2026-01-01"))
                .value(1.5)
                .build();
    }

    public static GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter
            groupDevOpsResearchAndAssessmentDoraMetricsListFilter() {
        return GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                .metric(GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)
                .startDate(LocalDate.parse("2026-01-01"))
                .endDate(LocalDate.parse("2026-01-01"))
                .interval(GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval.ALL)
                .environmentTiers(List.of(GitLabEnvironmentTier.PRODUCTION))
                .build();
    }

    public static GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter
            projectDevOpsResearchAndAssessmentDoraMetricsListFilter() {
        return GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                .metric(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)
                .startDate(LocalDate.parse("2026-01-01"))
                .endDate(LocalDate.parse("2026-01-01"))
                .interval(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.ALL)
                .environmentTiers(List.of(GitLabEnvironmentTier.PRODUCTION))
                .build();
    }
}

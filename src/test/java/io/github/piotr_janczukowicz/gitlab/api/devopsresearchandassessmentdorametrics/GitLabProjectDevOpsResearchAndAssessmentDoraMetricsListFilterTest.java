package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenMetricIsNull() {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder builder =
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder(
                                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                                        .metric(
                                                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric
                                                        .DEPLOYMENT_FREQUENCY)
                                        .startDate(LocalDate.parse("2026-01-01"))
                                        .endDate(LocalDate.parse("2026-01-01"))
                                        .interval(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.ALL)
                                        .environmentTiers(List.of(GitLabEnvironmentTier.PRODUCTION))
                                        .build())
                        .metric(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("metric");
    }

    @Test
    void constructor_shouldCopyEnvironmentTiers_whenSourceChanges() {
        final List<GitLabEnvironmentTier> source = new ArrayList<>(List.of(GitLabEnvironmentTier.PRODUCTION));
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter value =
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder(
                                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                                        .metric(
                                                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric
                                                        .DEPLOYMENT_FREQUENCY)
                                        .startDate(LocalDate.parse("2026-01-01"))
                                        .endDate(LocalDate.parse("2026-01-01"))
                                        .interval(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.ALL)
                                        .environmentTiers(List.of(GitLabEnvironmentTier.PRODUCTION))
                                        .build())
                        .environmentTiers(source)
                        .build();

        source.clear();

        assertThat(value.environmentTiers()).isEqualTo(List.of(GitLabEnvironmentTier.PRODUCTION));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter filter =
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                        .metric(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY)
                        .startDate(LocalDate.parse("2026-01-01"))
                        .endDate(LocalDate.parse("2026-01-01"))
                        .interval(GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.ALL)
                        .environmentTiers(List.of(GitLabEnvironmentTier.PRODUCTION))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("metric", List.of("deployment_frequency")),
                        Map.entry("start_date", List.of("2026-01-01")),
                        Map.entry("end_date", List.of("2026-01-01")),
                        Map.entry("interval", List.of("all")),
                        Map.entry("environment_tiers[]", List.of("production")));
    }

    @Test
    void toQueryValues_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter filter =
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter.of(
                        GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.DEPLOYMENT_FREQUENCY);

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("metric", List.of("deployment_frequency")));
    }
}

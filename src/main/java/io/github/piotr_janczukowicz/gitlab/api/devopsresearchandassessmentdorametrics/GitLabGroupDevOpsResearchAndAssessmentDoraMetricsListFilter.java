package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter(
        GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric metric,
        @Nullable LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval interval,
        @Nullable List<GitLabEnvironmentTier> environmentTiers) {
    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter {
        requireNonNull(metric, "metric");
        environmentTiers = ListUtils.copy(environmentTiers);
    }

    public static GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter of(
            final GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric metric) {
        return GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder.builder()
                .metric(metric)
                .build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("metric", metric, GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric::value)
                .value("start_date", startDate)
                .value("end_date", endDate)
                .value("interval", interval, GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval::value)
                .repeated("environment_tiers[]", environmentTiers, GitLabEnvironmentTier::value)
                .buildValues();
    }
}

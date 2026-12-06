package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder {

    private GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric metric;
    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval interval;
    private List<GitLabEnvironmentTier> environmentTiers;

    private GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder() {}

    public static GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder builder() {
        return new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder();
    }

    public static GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder builder(final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter from) {
        return new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder()
                .metric(from.metric())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .interval(from.interval())
                .environmentTiers(from.environmentTiers());
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder metric(final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric metric) {
        this.metric = metric;
        return this;
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder interval(final GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval interval) {
        this.interval = interval;
        return this;
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder environmentTiers(final List<GitLabEnvironmentTier> environmentTiers) {
        this.environmentTiers = environmentTiers;
        return this;
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter build() {
        return new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListFilter(metric, startDate, endDate, interval, environmentTiers);
    }
}

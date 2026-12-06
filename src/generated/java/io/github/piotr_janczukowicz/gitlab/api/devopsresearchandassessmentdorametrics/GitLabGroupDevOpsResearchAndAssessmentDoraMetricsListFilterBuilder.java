package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder {

    private GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric metric;
    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval interval;
    private List<GitLabEnvironmentTier> environmentTiers;

    private GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder() {}

    public static GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder builder() {
        return new GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder();
    }

    public static GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder builder(final GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter from) {
        return new GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder()
                .metric(from.metric())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .interval(from.interval())
                .environmentTiers(from.environmentTiers());
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder metric(final GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric metric) {
        this.metric = metric;
        return this;
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder interval(final GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval interval) {
        this.interval = interval;
        return this;
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilterBuilder environmentTiers(final List<GitLabEnvironmentTier> environmentTiers) {
        this.environmentTiers = environmentTiers;
        return this;
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter build() {
        return new GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListFilter(metric, startDate, endDate, interval, environmentTiers);
    }
}

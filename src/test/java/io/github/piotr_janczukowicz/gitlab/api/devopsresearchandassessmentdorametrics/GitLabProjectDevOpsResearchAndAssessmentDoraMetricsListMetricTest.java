package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetricTest
        extends AbstractClosedStringEnumTest<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric> {

    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetricTest() {
        super(
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric.class,
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric::of,
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListMetric::value,
                "unknown-value");
    }
}

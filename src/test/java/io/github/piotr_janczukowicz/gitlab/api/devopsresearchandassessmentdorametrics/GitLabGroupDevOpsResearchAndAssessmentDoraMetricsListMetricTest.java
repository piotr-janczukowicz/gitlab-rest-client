package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetricTest
        extends AbstractClosedStringEnumTest<GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric> {

    GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetricTest() {
        super(
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric.class,
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric::of,
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListMetric::value,
                "unknown-value");
    }
}

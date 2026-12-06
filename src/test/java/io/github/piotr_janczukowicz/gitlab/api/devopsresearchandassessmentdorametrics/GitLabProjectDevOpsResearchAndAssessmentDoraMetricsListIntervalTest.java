package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListIntervalTest
        extends AbstractClosedStringEnumTest<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval> {

    GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListIntervalTest() {
        super(
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval.class,
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval::of,
                GitLabProjectDevOpsResearchAndAssessmentDoraMetricsListInterval::value,
                "unknown-value");
    }
}

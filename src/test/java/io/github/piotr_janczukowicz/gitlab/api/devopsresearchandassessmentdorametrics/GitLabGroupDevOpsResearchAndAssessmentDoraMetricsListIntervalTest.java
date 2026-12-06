package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListIntervalTest
        extends AbstractClosedStringEnumTest<GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval> {

    GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListIntervalTest() {
        super(
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval.class,
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval::of,
                GitLabGroupDevOpsResearchAndAssessmentDoraMetricsListInterval::value,
                "unknown-value");
    }
}

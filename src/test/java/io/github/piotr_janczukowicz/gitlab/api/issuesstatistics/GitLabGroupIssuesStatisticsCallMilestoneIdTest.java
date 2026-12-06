package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesStatisticsCallMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupIssuesStatisticsCallMilestoneId> {

    GitLabGroupIssuesStatisticsCallMilestoneIdTest() {
        super(
                GitLabGroupIssuesStatisticsCallMilestoneId.class,
                GitLabGroupIssuesStatisticsCallMilestoneId::of,
                GitLabGroupIssuesStatisticsCallMilestoneId::value,
                "unknown-value");
    }
}

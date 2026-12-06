package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesStatisticsCallMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesStatisticsCallMilestoneId> {

    GitLabProjectIssuesStatisticsCallMilestoneIdTest() {
        super(
                GitLabProjectIssuesStatisticsCallMilestoneId.class,
                GitLabProjectIssuesStatisticsCallMilestoneId::of,
                GitLabProjectIssuesStatisticsCallMilestoneId::value,
                "unknown-value");
    }
}

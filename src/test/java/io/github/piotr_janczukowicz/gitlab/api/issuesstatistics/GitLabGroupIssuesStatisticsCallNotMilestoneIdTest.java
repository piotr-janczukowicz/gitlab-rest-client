package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesStatisticsCallNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupIssuesStatisticsCallNotMilestoneId> {

    GitLabGroupIssuesStatisticsCallNotMilestoneIdTest() {
        super(
                GitLabGroupIssuesStatisticsCallNotMilestoneId.class,
                GitLabGroupIssuesStatisticsCallNotMilestoneId::of,
                GitLabGroupIssuesStatisticsCallNotMilestoneId::value,
                "unknown-value");
    }
}

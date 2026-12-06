package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesStatisticsCallNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesStatisticsCallNotMilestoneId> {

    GitLabProjectIssuesStatisticsCallNotMilestoneIdTest() {
        super(
                GitLabProjectIssuesStatisticsCallNotMilestoneId.class,
                GitLabProjectIssuesStatisticsCallNotMilestoneId::of,
                GitLabProjectIssuesStatisticsCallNotMilestoneId::value,
                "unknown-value");
    }
}

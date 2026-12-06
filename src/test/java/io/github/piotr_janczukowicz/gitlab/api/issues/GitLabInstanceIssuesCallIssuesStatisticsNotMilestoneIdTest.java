package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId> {

    GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneIdTest() {
        super(
                GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId.class,
                GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId::of,
                GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId::value,
                "unknown-value");
    }
}

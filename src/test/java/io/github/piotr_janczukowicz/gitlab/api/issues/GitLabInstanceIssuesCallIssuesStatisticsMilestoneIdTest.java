package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesCallIssuesStatisticsMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesCallIssuesStatisticsMilestoneId> {

    GitLabInstanceIssuesCallIssuesStatisticsMilestoneIdTest() {
        super(
                GitLabInstanceIssuesCallIssuesStatisticsMilestoneId.class,
                GitLabInstanceIssuesCallIssuesStatisticsMilestoneId::of,
                GitLabInstanceIssuesCallIssuesStatisticsMilestoneId::value,
                "unknown-value");
    }
}

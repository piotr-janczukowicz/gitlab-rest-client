package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListMilestoneIdTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListMilestoneId> {

    GitLabGroupIssuesListMilestoneIdTest() {
        super(
                GitLabGroupIssuesListMilestoneId.class,
                GitLabGroupIssuesListMilestoneId::of,
                GitLabGroupIssuesListMilestoneId::value,
                "unknown-value");
    }
}

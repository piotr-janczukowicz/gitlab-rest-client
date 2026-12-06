package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListMilestoneId> {

    GitLabInstanceIssuesListMilestoneIdTest() {
        super(
                GitLabInstanceIssuesListMilestoneId.class,
                GitLabInstanceIssuesListMilestoneId::of,
                GitLabInstanceIssuesListMilestoneId::value,
                "unknown-value");
    }
}

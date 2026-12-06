package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListNotMilestoneId> {

    GitLabInstanceIssuesListNotMilestoneIdTest() {
        super(
                GitLabInstanceIssuesListNotMilestoneId.class,
                GitLabInstanceIssuesListNotMilestoneId::of,
                GitLabInstanceIssuesListNotMilestoneId::value,
                "unknown-value");
    }
}

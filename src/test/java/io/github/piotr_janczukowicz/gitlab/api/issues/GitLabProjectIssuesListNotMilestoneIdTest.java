package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesListNotMilestoneId> {

    GitLabProjectIssuesListNotMilestoneIdTest() {
        super(
                GitLabProjectIssuesListNotMilestoneId.class,
                GitLabProjectIssuesListNotMilestoneId::of,
                GitLabProjectIssuesListNotMilestoneId::value,
                "unknown-value");
    }
}

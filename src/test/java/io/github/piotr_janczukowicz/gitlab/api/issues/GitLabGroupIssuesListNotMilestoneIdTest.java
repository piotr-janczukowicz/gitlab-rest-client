package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListNotMilestoneIdTest
        extends AbstractClosedStringEnumTest<GitLabGroupIssuesListNotMilestoneId> {

    GitLabGroupIssuesListNotMilestoneIdTest() {
        super(
                GitLabGroupIssuesListNotMilestoneId.class,
                GitLabGroupIssuesListNotMilestoneId::of,
                GitLabGroupIssuesListNotMilestoneId::value,
                "unknown-value");
    }
}

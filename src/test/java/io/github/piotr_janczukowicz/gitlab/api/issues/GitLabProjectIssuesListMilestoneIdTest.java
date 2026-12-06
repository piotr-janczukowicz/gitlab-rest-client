package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListMilestoneIdTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesListMilestoneId> {

    GitLabProjectIssuesListMilestoneIdTest() {
        super(
                GitLabProjectIssuesListMilestoneId.class,
                GitLabProjectIssuesListMilestoneId::of,
                GitLabProjectIssuesListMilestoneId::value,
                "unknown-value");
    }
}

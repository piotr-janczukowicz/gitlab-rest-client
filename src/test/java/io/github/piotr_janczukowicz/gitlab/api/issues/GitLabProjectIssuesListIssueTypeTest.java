package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListIssueTypeTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesListIssueType> {

    GitLabProjectIssuesListIssueTypeTest() {
        super(
                GitLabProjectIssuesListIssueType.class,
                GitLabProjectIssuesListIssueType::of,
                GitLabProjectIssuesListIssueType::value,
                "unknown-value");
    }
}

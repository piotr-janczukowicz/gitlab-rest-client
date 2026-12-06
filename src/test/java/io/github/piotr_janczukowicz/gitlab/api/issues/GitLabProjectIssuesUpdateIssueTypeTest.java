package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesUpdateIssueTypeTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesUpdateIssueType> {

    GitLabProjectIssuesUpdateIssueTypeTest() {
        super(
                GitLabProjectIssuesUpdateIssueType.class,
                GitLabProjectIssuesUpdateIssueType::of,
                GitLabProjectIssuesUpdateIssueType::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesCreateIssueTypeTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesCreateIssueType> {

    GitLabProjectIssuesCreateIssueTypeTest() {
        super(
                GitLabProjectIssuesCreateIssueType.class,
                GitLabProjectIssuesCreateIssueType::of,
                GitLabProjectIssuesCreateIssueType::value,
                "unknown-value");
    }
}

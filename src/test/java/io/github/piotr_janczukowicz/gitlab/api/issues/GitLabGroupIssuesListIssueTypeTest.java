package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListIssueTypeTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListIssueType> {

    GitLabGroupIssuesListIssueTypeTest() {
        super(
                GitLabGroupIssuesListIssueType.class,
                GitLabGroupIssuesListIssueType::of,
                GitLabGroupIssuesListIssueType::value,
                "unknown-value");
    }
}

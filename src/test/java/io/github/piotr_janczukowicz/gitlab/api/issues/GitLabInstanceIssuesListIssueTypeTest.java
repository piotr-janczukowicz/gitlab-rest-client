package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListIssueTypeTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListIssueType> {

    GitLabInstanceIssuesListIssueTypeTest() {
        super(
                GitLabInstanceIssuesListIssueType.class,
                GitLabInstanceIssuesListIssueType::of,
                GitLabInstanceIssuesListIssueType::value,
                "unknown-value");
    }
}

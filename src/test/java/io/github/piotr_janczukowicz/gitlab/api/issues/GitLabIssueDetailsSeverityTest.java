package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueDetailsSeverityTest extends AbstractOpenStringEnumTest<GitLabIssueDetailsSeverity> {

    GitLabIssueDetailsSeverityTest() {
        super(
                GitLabIssueDetailsSeverity.class,
                GitLabIssueDetailsSeverity::of,
                GitLabIssueDetailsSeverity::value,
                "unknown-value",
                GitLabIssueDetailsSeverity.UNRECOGNIZED);
    }
}

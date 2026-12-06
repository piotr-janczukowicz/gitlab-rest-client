package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueTypeTest extends AbstractOpenStringEnumTest<GitLabIssueType> {

    GitLabIssueTypeTest() {
        super(
                GitLabIssueType.class,
                GitLabIssueType::of,
                GitLabIssueType::value,
                "unknown-value",
                GitLabIssueType.UNRECOGNIZED);
    }
}

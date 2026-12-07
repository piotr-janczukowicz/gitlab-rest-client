package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueDetailsTypeTest extends AbstractOpenStringEnumTest<GitLabIssueDetailsType> {

    GitLabIssueDetailsTypeTest() {
        super(
                GitLabIssueDetailsType.class,
                GitLabIssueDetailsType::of,
                GitLabIssueDetailsType::value,
                "unknown-value",
                GitLabIssueDetailsType.UNRECOGNIZED);
    }
}

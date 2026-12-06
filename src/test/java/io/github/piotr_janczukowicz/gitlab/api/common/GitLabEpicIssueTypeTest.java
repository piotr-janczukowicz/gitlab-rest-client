package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabEpicIssueTypeTest extends AbstractOpenStringEnumTest<GitLabEpicIssueType> {

    GitLabEpicIssueTypeTest() {
        super(
                GitLabEpicIssueType.class,
                GitLabEpicIssueType::of,
                GitLabEpicIssueType::value,
                "unknown-value",
                GitLabEpicIssueType.UNRECOGNIZED);
    }
}

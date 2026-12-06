package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueBasicTypeTest extends AbstractOpenStringEnumTest<GitLabIssueBasicType> {

    GitLabIssueBasicTypeTest() {
        super(
                GitLabIssueBasicType.class,
                GitLabIssueBasicType::of,
                GitLabIssueBasicType::value,
                "unknown-value",
                GitLabIssueBasicType.UNRECOGNIZED);
    }
}

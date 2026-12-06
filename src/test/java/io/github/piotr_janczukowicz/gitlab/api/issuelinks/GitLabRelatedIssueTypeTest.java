package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRelatedIssueTypeTest extends AbstractOpenStringEnumTest<GitLabRelatedIssueType> {

    GitLabRelatedIssueTypeTest() {
        super(
                GitLabRelatedIssueType.class,
                GitLabRelatedIssueType::of,
                GitLabRelatedIssueType::value,
                "unknown-value",
                GitLabRelatedIssueType.UNRECOGNIZED);
    }
}

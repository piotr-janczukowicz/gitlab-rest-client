package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRelatedIssueSeverityTest extends AbstractOpenStringEnumTest<GitLabRelatedIssueSeverity> {

    GitLabRelatedIssueSeverityTest() {
        super(
                GitLabRelatedIssueSeverity.class,
                GitLabRelatedIssueSeverity::of,
                GitLabRelatedIssueSeverity::value,
                "unknown-value",
                GitLabRelatedIssueSeverity.UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueSeverityTest extends AbstractOpenStringEnumTest<GitLabIssueSeverity> {

    GitLabIssueSeverityTest() {
        super(
                GitLabIssueSeverity.class,
                GitLabIssueSeverity::of,
                GitLabIssueSeverity::value,
                "unknown-value",
                GitLabIssueSeverity.UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabEpicIssueSeverityTest extends AbstractOpenStringEnumTest<GitLabEpicIssueSeverity> {

    GitLabEpicIssueSeverityTest() {
        super(
                GitLabEpicIssueSeverity.class,
                GitLabEpicIssueSeverity::of,
                GitLabEpicIssueSeverity::value,
                "unknown-value",
                GitLabEpicIssueSeverity.UNRECOGNIZED);
    }
}

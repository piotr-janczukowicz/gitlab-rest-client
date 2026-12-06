package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesUpdateSeverityTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesUpdateSeverity> {

    GitLabProjectIssuesUpdateSeverityTest() {
        super(
                GitLabProjectIssuesUpdateSeverity.class,
                GitLabProjectIssuesUpdateSeverity::of,
                GitLabProjectIssuesUpdateSeverity::value,
                "unknown-value");
    }
}

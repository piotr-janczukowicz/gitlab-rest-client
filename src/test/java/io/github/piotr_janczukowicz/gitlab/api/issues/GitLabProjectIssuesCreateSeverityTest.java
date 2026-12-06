package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesCreateSeverityTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesCreateSeverity> {

    GitLabProjectIssuesCreateSeverityTest() {
        super(
                GitLabProjectIssuesCreateSeverity.class,
                GitLabProjectIssuesCreateSeverity::of,
                GitLabProjectIssuesCreateSeverity::value,
                "unknown-value");
    }
}

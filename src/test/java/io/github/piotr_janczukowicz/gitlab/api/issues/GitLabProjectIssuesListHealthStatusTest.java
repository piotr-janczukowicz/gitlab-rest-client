package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesListHealthStatus> {

    GitLabProjectIssuesListHealthStatusTest() {
        super(
                GitLabProjectIssuesListHealthStatus.class,
                GitLabProjectIssuesListHealthStatus::of,
                GitLabProjectIssuesListHealthStatus::value,
                "unknown-value");
    }
}

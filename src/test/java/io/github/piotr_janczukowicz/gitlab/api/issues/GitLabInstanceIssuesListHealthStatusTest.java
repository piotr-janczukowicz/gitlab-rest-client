package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListHealthStatus> {

    GitLabInstanceIssuesListHealthStatusTest() {
        super(
                GitLabInstanceIssuesListHealthStatus.class,
                GitLabInstanceIssuesListHealthStatus::of,
                GitLabInstanceIssuesListHealthStatus::value,
                "unknown-value");
    }
}

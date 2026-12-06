package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListHealthStatusTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListHealthStatus> {

    GitLabGroupIssuesListHealthStatusTest() {
        super(
                GitLabGroupIssuesListHealthStatus.class,
                GitLabGroupIssuesListHealthStatus::of,
                GitLabGroupIssuesListHealthStatus::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesCallIssuesStatisticsHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesCallIssuesStatisticsHealthStatus> {

    GitLabInstanceIssuesCallIssuesStatisticsHealthStatusTest() {
        super(
                GitLabInstanceIssuesCallIssuesStatisticsHealthStatus.class,
                GitLabInstanceIssuesCallIssuesStatisticsHealthStatus::of,
                GitLabInstanceIssuesCallIssuesStatisticsHealthStatus::value,
                "unknown-value");
    }
}

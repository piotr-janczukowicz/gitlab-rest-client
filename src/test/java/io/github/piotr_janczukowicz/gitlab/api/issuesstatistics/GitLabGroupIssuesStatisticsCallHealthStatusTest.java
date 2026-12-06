package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesStatisticsCallHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupIssuesStatisticsCallHealthStatus> {

    GitLabGroupIssuesStatisticsCallHealthStatusTest() {
        super(
                GitLabGroupIssuesStatisticsCallHealthStatus.class,
                GitLabGroupIssuesStatisticsCallHealthStatus::of,
                GitLabGroupIssuesStatisticsCallHealthStatus::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesStatisticsCallHealthStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesStatisticsCallHealthStatus> {

    GitLabProjectIssuesStatisticsCallHealthStatusTest() {
        super(
                GitLabProjectIssuesStatisticsCallHealthStatus.class,
                GitLabProjectIssuesStatisticsCallHealthStatus::of,
                GitLabProjectIssuesStatisticsCallHealthStatus::value,
                "unknown-value");
    }
}

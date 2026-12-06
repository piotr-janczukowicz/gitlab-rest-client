package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesStatisticsCallScopeTest
        extends AbstractClosedStringEnumTest<GitLabGroupIssuesStatisticsCallScope> {

    GitLabGroupIssuesStatisticsCallScopeTest() {
        super(
                GitLabGroupIssuesStatisticsCallScope.class,
                GitLabGroupIssuesStatisticsCallScope::of,
                GitLabGroupIssuesStatisticsCallScope::value,
                "unknown-value");
    }
}

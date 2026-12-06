package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesStatisticsCallScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectIssuesStatisticsCallScope> {

    GitLabProjectIssuesStatisticsCallScopeTest() {
        super(
                GitLabProjectIssuesStatisticsCallScope.class,
                GitLabProjectIssuesStatisticsCallScope::of,
                GitLabProjectIssuesStatisticsCallScope::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesCallIssuesStatisticsScopeTest
        extends AbstractClosedStringEnumTest<GitLabInstanceIssuesCallIssuesStatisticsScope> {

    GitLabInstanceIssuesCallIssuesStatisticsScopeTest() {
        super(
                GitLabInstanceIssuesCallIssuesStatisticsScope.class,
                GitLabInstanceIssuesCallIssuesStatisticsScope::of,
                GitLabInstanceIssuesCallIssuesStatisticsScope::value,
                "unknown-value");
    }
}

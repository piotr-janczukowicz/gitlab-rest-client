package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListScopeTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListScope> {

    GitLabGroupIssuesListScopeTest() {
        super(
                GitLabGroupIssuesListScope.class,
                GitLabGroupIssuesListScope::of,
                GitLabGroupIssuesListScope::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListScopeTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesListScope> {

    GitLabProjectIssuesListScopeTest() {
        super(
                GitLabProjectIssuesListScope.class,
                GitLabProjectIssuesListScope::of,
                GitLabProjectIssuesListScope::value,
                "unknown-value");
    }
}

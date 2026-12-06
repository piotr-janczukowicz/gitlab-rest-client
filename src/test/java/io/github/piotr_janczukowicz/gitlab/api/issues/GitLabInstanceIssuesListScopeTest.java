package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListScopeTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListScope> {

    GitLabInstanceIssuesListScopeTest() {
        super(
                GitLabInstanceIssuesListScope.class,
                GitLabInstanceIssuesListScope::of,
                GitLabInstanceIssuesListScope::value,
                "unknown-value");
    }
}

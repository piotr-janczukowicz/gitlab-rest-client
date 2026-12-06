package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRunnersListScopeTest extends AbstractClosedStringEnumTest<GitLabProjectRunnersListScope> {

    GitLabProjectRunnersListScopeTest() {
        super(
                GitLabProjectRunnersListScope.class,
                GitLabProjectRunnersListScope::of,
                GitLabProjectRunnersListScope::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListScopeTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListScope> {

    GitLabInstanceRunnersListScopeTest() {
        super(
                GitLabInstanceRunnersListScope.class,
                GitLabInstanceRunnersListScope::of,
                GitLabInstanceRunnersListScope::value,
                "unknown-value");
    }
}

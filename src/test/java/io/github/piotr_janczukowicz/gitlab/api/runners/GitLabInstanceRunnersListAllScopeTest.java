package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceRunnersListAllScopeTest extends AbstractClosedStringEnumTest<GitLabInstanceRunnersListAllScope> {

    GitLabInstanceRunnersListAllScopeTest() {
        super(
                GitLabInstanceRunnersListAllScope.class,
                GitLabInstanceRunnersListAllScope::of,
                GitLabInstanceRunnersListAllScope::value,
                "unknown-value");
    }
}

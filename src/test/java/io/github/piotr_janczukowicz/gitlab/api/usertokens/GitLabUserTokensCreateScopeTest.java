package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserTokensCreateScopeTest extends AbstractClosedStringEnumTest<GitLabUserTokensCreateScope> {

    GitLabUserTokensCreateScopeTest() {
        super(
                GitLabUserTokensCreateScope.class,
                GitLabUserTokensCreateScope::of,
                GitLabUserTokensCreateScope::value,
                "unknown-value");
    }
}

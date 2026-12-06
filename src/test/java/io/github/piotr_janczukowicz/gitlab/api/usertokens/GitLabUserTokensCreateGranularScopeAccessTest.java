package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserTokensCreateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabUserTokensCreateGranularScopeAccess> {

    GitLabUserTokensCreateGranularScopeAccessTest() {
        super(
                GitLabUserTokensCreateGranularScopeAccess.class,
                GitLabUserTokensCreateGranularScopeAccess::of,
                GitLabUserTokensCreateGranularScopeAccess::value,
                "unknown-value");
    }
}

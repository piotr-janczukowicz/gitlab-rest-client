package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectServiceAccountsCreatePersonalAccessTokenScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectServiceAccountsCreatePersonalAccessTokenScope> {

    GitLabProjectServiceAccountsCreatePersonalAccessTokenScopeTest() {
        super(
                GitLabProjectServiceAccountsCreatePersonalAccessTokenScope.class,
                GitLabProjectServiceAccountsCreatePersonalAccessTokenScope::of,
                GitLabProjectServiceAccountsCreatePersonalAccessTokenScope::value,
                "unknown-value");
    }
}

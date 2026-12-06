package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupServiceAccountsCreatePersonalAccessTokenScopeTest
        extends AbstractClosedStringEnumTest<GitLabGroupServiceAccountsCreatePersonalAccessTokenScope> {

    GitLabGroupServiceAccountsCreatePersonalAccessTokenScopeTest() {
        super(
                GitLabGroupServiceAccountsCreatePersonalAccessTokenScope.class,
                GitLabGroupServiceAccountsCreatePersonalAccessTokenScope::of,
                GitLabGroupServiceAccountsCreatePersonalAccessTokenScope::value,
                "unknown-value");
    }
}

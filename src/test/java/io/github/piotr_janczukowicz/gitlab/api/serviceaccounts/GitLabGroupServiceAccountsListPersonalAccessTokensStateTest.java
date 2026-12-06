package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupServiceAccountsListPersonalAccessTokensStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupServiceAccountsListPersonalAccessTokensState> {

    GitLabGroupServiceAccountsListPersonalAccessTokensStateTest() {
        super(
                GitLabGroupServiceAccountsListPersonalAccessTokensState.class,
                GitLabGroupServiceAccountsListPersonalAccessTokensState::of,
                GitLabGroupServiceAccountsListPersonalAccessTokensState::value,
                "unknown-value");
    }
}

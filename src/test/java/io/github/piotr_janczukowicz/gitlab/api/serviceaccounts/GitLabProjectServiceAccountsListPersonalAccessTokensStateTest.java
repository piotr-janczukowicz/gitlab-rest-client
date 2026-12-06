package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectServiceAccountsListPersonalAccessTokensStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectServiceAccountsListPersonalAccessTokensState> {

    GitLabProjectServiceAccountsListPersonalAccessTokensStateTest() {
        super(
                GitLabProjectServiceAccountsListPersonalAccessTokensState.class,
                GitLabProjectServiceAccountsListPersonalAccessTokensState::of,
                GitLabProjectServiceAccountsListPersonalAccessTokensState::value,
                "unknown-value");
    }
}

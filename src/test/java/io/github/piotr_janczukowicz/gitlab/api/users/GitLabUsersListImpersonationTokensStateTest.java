package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersListImpersonationTokensStateTest
        extends AbstractClosedStringEnumTest<GitLabUsersListImpersonationTokensState> {

    GitLabUsersListImpersonationTokensStateTest() {
        super(
                GitLabUsersListImpersonationTokensState.class,
                GitLabUsersListImpersonationTokensState::of,
                GitLabUsersListImpersonationTokensState::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListManagePersonalAccessTokensStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupListManagePersonalAccessTokensState> {

    GitLabGroupListManagePersonalAccessTokensStateTest() {
        super(
                GitLabGroupListManagePersonalAccessTokensState.class,
                GitLabGroupListManagePersonalAccessTokensState::of,
                GitLabGroupListManagePersonalAccessTokensState::value,
                "unknown-value");
    }
}

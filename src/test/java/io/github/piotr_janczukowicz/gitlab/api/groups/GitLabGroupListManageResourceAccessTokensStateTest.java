package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListManageResourceAccessTokensStateTest
        extends AbstractClosedStringEnumTest<GitLabGroupListManageResourceAccessTokensState> {

    GitLabGroupListManageResourceAccessTokensStateTest() {
        super(
                GitLabGroupListManageResourceAccessTokensState.class,
                GitLabGroupListManageResourceAccessTokensState::of,
                GitLabGroupListManageResourceAccessTokensState::value,
                "unknown-value");
    }
}

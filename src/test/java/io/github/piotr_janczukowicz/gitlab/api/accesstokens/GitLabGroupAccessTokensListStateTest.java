package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAccessTokensListStateTest extends AbstractClosedStringEnumTest<GitLabGroupAccessTokensListState> {

    GitLabGroupAccessTokensListStateTest() {
        super(
                GitLabGroupAccessTokensListState.class,
                GitLabGroupAccessTokensListState::of,
                GitLabGroupAccessTokensListState::value,
                "unknown-value");
    }
}

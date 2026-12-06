package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectAccessTokensListStateTest extends AbstractClosedStringEnumTest<GitLabProjectAccessTokensListState> {

    GitLabProjectAccessTokensListStateTest() {
        super(
                GitLabProjectAccessTokensListState.class,
                GitLabProjectAccessTokensListState::of,
                GitLabProjectAccessTokensListState::value,
                "unknown-value");
    }
}

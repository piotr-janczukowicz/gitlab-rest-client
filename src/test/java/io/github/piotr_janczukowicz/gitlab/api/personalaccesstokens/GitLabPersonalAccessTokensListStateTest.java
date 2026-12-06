package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPersonalAccessTokensListStateTest
        extends AbstractClosedStringEnumTest<GitLabPersonalAccessTokensListState> {

    GitLabPersonalAccessTokensListStateTest() {
        super(
                GitLabPersonalAccessTokensListState.class,
                GitLabPersonalAccessTokensListState::of,
                GitLabPersonalAccessTokensListState::value,
                "unknown-value");
    }
}

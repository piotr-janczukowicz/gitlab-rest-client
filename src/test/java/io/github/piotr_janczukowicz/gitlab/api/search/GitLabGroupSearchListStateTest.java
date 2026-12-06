package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupSearchListStateTest extends AbstractClosedStringEnumTest<GitLabGroupSearchListState> {

    GitLabGroupSearchListStateTest() {
        super(
                GitLabGroupSearchListState.class,
                GitLabGroupSearchListState::of,
                GitLabGroupSearchListState::value,
                "unknown-value");
    }
}

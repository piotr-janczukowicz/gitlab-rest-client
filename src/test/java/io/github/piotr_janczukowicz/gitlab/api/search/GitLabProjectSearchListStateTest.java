package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectSearchListStateTest extends AbstractClosedStringEnumTest<GitLabProjectSearchListState> {

    GitLabProjectSearchListStateTest() {
        super(
                GitLabProjectSearchListState.class,
                GitLabProjectSearchListState::of,
                GitLabProjectSearchListState::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceSearchListStateTest extends AbstractClosedStringEnumTest<GitLabInstanceSearchListState> {

    GitLabInstanceSearchListStateTest() {
        super(
                GitLabInstanceSearchListState.class,
                GitLabInstanceSearchListState::of,
                GitLabInstanceSearchListState::value,
                "unknown-value");
    }
}

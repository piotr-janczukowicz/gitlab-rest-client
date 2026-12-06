package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIterationsListStateTest extends AbstractClosedStringEnumTest<GitLabGroupIterationsListState> {

    GitLabGroupIterationsListStateTest() {
        super(
                GitLabGroupIterationsListState.class,
                GitLabGroupIterationsListState::of,
                GitLabGroupIterationsListState::value,
                "unknown-value");
    }
}

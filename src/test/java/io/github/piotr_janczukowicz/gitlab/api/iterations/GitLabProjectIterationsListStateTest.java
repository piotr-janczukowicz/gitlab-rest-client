package io.github.piotr_janczukowicz.gitlab.api.iterations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIterationsListStateTest extends AbstractClosedStringEnumTest<GitLabProjectIterationsListState> {

    GitLabProjectIterationsListStateTest() {
        super(
                GitLabProjectIterationsListState.class,
                GitLabProjectIterationsListState::of,
                GitLabProjectIterationsListState::value,
                "unknown-value");
    }
}

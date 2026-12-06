package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListStateTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListState> {

    GitLabGroupEpicsListStateTest() {
        super(
                GitLabGroupEpicsListState.class,
                GitLabGroupEpicsListState::of,
                GitLabGroupEpicsListState::value,
                "unknown-value");
    }
}

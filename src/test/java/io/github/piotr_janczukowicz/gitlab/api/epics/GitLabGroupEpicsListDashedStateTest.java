package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListDashedStateTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListDashedState> {

    GitLabGroupEpicsListDashedStateTest() {
        super(
                GitLabGroupEpicsListDashedState.class,
                GitLabGroupEpicsListDashedState::of,
                GitLabGroupEpicsListDashedState::value,
                "unknown-value");
    }
}

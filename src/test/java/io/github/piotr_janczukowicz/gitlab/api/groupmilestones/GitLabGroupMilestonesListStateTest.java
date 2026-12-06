package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMilestonesListStateTest extends AbstractClosedStringEnumTest<GitLabGroupMilestonesListState> {

    GitLabGroupMilestonesListStateTest() {
        super(
                GitLabGroupMilestonesListState.class,
                GitLabGroupMilestonesListState::of,
                GitLabGroupMilestonesListState::value,
                "unknown-value");
    }
}

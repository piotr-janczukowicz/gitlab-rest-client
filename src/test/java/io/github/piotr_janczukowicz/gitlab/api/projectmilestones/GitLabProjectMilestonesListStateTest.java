package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMilestonesListStateTest extends AbstractClosedStringEnumTest<GitLabProjectMilestonesListState> {

    GitLabProjectMilestonesListStateTest() {
        super(
                GitLabProjectMilestonesListState.class,
                GitLabProjectMilestonesListState::of,
                GitLabProjectMilestonesListState::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMilestonesListSortTest extends AbstractClosedStringEnumTest<GitLabProjectMilestonesListSort> {

    GitLabProjectMilestonesListSortTest() {
        super(
                GitLabProjectMilestonesListSort.class,
                GitLabProjectMilestonesListSort::of,
                GitLabProjectMilestonesListSort::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMilestonesListSortTest extends AbstractClosedStringEnumTest<GitLabGroupMilestonesListSort> {

    GitLabGroupMilestonesListSortTest() {
        super(
                GitLabGroupMilestonesListSort.class,
                GitLabGroupMilestonesListSort::of,
                GitLabGroupMilestonesListSort::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListSortTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListSort> {

    GitLabGroupEpicsListSortTest() {
        super(
                GitLabGroupEpicsListSort.class,
                GitLabGroupEpicsListSort::of,
                GitLabGroupEpicsListSort::value,
                "unknown-value");
    }
}

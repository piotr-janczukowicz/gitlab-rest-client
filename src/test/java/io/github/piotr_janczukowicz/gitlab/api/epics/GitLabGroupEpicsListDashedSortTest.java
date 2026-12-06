package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupEpicsListDashedSortTest extends AbstractClosedStringEnumTest<GitLabGroupEpicsListDashedSort> {

    GitLabGroupEpicsListDashedSortTest() {
        super(
                GitLabGroupEpicsListDashedSort.class,
                GitLabGroupEpicsListDashedSort::of,
                GitLabGroupEpicsListDashedSort::value,
                "unknown-value");
    }
}

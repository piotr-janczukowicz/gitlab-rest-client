package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsSort> {

    GitLabGroupWorkItemsListWorkItemsSortTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsSort.class,
                GitLabGroupWorkItemsListWorkItemsSort::of,
                GitLabGroupWorkItemsListWorkItemsSort::value,
                "unknown-value");
    }
}

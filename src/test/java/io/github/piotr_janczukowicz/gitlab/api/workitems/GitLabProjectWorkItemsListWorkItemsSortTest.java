package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsSort> {

    GitLabProjectWorkItemsListWorkItemsSortTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsSort.class,
                GitLabProjectWorkItemsListWorkItemsSort::of,
                GitLabProjectWorkItemsListWorkItemsSort::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotesActivityFilter> {

    GitLabProjectWorkItemsListWorkItemsNotesActivityFilterTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotesActivityFilter.class,
                GitLabProjectWorkItemsListWorkItemsNotesActivityFilter::of,
                GitLabProjectWorkItemsListWorkItemsNotesActivityFilter::value,
                "unknown-value");
    }
}

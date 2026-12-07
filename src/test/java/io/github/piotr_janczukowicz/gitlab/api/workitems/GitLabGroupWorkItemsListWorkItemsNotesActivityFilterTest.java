package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotesActivityFilter> {

    GitLabGroupWorkItemsListWorkItemsNotesActivityFilterTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotesActivityFilter.class,
                GitLabGroupWorkItemsListWorkItemsNotesActivityFilter::of,
                GitLabGroupWorkItemsListWorkItemsNotesActivityFilter::value,
                "unknown-value");
    }
}

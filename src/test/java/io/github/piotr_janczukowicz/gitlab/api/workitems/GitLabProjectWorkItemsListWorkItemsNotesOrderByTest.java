package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectWorkItemsListWorkItemsNotesOrderBy> {

    GitLabProjectWorkItemsListWorkItemsNotesOrderByTest() {
        super(
                GitLabProjectWorkItemsListWorkItemsNotesOrderBy.class,
                GitLabProjectWorkItemsListWorkItemsNotesOrderBy::of,
                GitLabProjectWorkItemsListWorkItemsNotesOrderBy::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupWorkItemsListWorkItemsNotesOrderBy> {

    GitLabGroupWorkItemsListWorkItemsNotesOrderByTest() {
        super(
                GitLabGroupWorkItemsListWorkItemsNotesOrderBy.class,
                GitLabGroupWorkItemsListWorkItemsNotesOrderBy::of,
                GitLabGroupWorkItemsListWorkItemsNotesOrderBy::value,
                "unknown-value");
    }
}

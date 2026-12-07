package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy> {

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderByTest() {
        super(
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy.class,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy::of,
                GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListRequestsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListRequestsNotesOrderBy> {

    GitLabProjectNotesListRequestsNotesOrderByTest() {
        super(
                GitLabProjectNotesListRequestsNotesOrderBy.class,
                GitLabProjectNotesListRequestsNotesOrderBy::of,
                GitLabProjectNotesListRequestsNotesOrderBy::value,
                "unknown-value");
    }
}

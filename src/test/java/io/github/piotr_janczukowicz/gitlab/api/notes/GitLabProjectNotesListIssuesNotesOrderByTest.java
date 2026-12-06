package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListIssuesNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListIssuesNotesOrderBy> {

    GitLabProjectNotesListIssuesNotesOrderByTest() {
        super(
                GitLabProjectNotesListIssuesNotesOrderBy.class,
                GitLabProjectNotesListIssuesNotesOrderBy::of,
                GitLabProjectNotesListIssuesNotesOrderBy::value,
                "unknown-value");
    }
}

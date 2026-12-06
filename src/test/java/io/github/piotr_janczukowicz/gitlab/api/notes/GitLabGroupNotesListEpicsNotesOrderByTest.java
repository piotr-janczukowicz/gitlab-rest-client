package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListEpicsNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabGroupNotesListEpicsNotesOrderBy> {

    GitLabGroupNotesListEpicsNotesOrderByTest() {
        super(
                GitLabGroupNotesListEpicsNotesOrderBy.class,
                GitLabGroupNotesListEpicsNotesOrderBy::of,
                GitLabGroupNotesListEpicsNotesOrderBy::value,
                "unknown-value");
    }
}

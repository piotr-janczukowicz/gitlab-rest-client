package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupNotesListEpicsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabGroupNotesListEpicsNotesActivityFilter> {

    GitLabGroupNotesListEpicsNotesActivityFilterTest() {
        super(
                GitLabGroupNotesListEpicsNotesActivityFilter.class,
                GitLabGroupNotesListEpicsNotesActivityFilter::of,
                GitLabGroupNotesListEpicsNotesActivityFilter::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectNotesListSnippetsNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectNotesListSnippetsNotesActivityFilter> {

    GitLabProjectNotesListSnippetsNotesActivityFilterTest() {
        super(
                GitLabProjectNotesListSnippetsNotesActivityFilter.class,
                GitLabProjectNotesListSnippetsNotesActivityFilter::of,
                GitLabProjectNotesListSnippetsNotesActivityFilter::value,
                "unknown-value");
    }
}

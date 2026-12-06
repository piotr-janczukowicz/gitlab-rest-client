package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectVulnerabilitiesListNotesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectVulnerabilitiesListNotesSort> {

    GitLabProjectVulnerabilitiesListNotesSortTest() {
        super(
                GitLabProjectVulnerabilitiesListNotesSort.class,
                GitLabProjectVulnerabilitiesListNotesSort::of,
                GitLabProjectVulnerabilitiesListNotesSort::value,
                "unknown-value");
    }
}

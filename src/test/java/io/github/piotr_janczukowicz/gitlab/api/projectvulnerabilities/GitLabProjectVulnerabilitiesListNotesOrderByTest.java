package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectVulnerabilitiesListNotesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectVulnerabilitiesListNotesOrderBy> {

    GitLabProjectVulnerabilitiesListNotesOrderByTest() {
        super(
                GitLabProjectVulnerabilitiesListNotesOrderBy.class,
                GitLabProjectVulnerabilitiesListNotesOrderBy::of,
                GitLabProjectVulnerabilitiesListNotesOrderBy::value,
                "unknown-value");
    }
}

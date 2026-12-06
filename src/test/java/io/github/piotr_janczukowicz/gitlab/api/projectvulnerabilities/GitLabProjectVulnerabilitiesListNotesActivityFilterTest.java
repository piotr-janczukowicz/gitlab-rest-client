package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectVulnerabilitiesListNotesActivityFilterTest
        extends AbstractClosedStringEnumTest<GitLabProjectVulnerabilitiesListNotesActivityFilter> {

    GitLabProjectVulnerabilitiesListNotesActivityFilterTest() {
        super(
                GitLabProjectVulnerabilitiesListNotesActivityFilter.class,
                GitLabProjectVulnerabilitiesListNotesActivityFilter::of,
                GitLabProjectVulnerabilitiesListNotesActivityFilter::value,
                "unknown-value");
    }
}

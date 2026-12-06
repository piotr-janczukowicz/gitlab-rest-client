package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabApplicationsCreateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabApplicationsCreateGranularScopeAccess> {

    GitLabApplicationsCreateGranularScopeAccessTest() {
        super(
                GitLabApplicationsCreateGranularScopeAccess.class,
                GitLabApplicationsCreateGranularScopeAccess::of,
                GitLabApplicationsCreateGranularScopeAccess::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserApplicationsCreateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabUserApplicationsCreateGranularScopeAccess> {

    GitLabUserApplicationsCreateGranularScopeAccessTest() {
        super(
                GitLabUserApplicationsCreateGranularScopeAccess.class,
                GitLabUserApplicationsCreateGranularScopeAccess::of,
                GitLabUserApplicationsCreateGranularScopeAccess::value,
                "unknown-value");
    }
}

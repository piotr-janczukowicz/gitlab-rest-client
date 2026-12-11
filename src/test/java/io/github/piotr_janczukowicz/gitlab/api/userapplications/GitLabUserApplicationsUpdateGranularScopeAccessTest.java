package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserApplicationsUpdateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabUserApplicationsUpdateGranularScopeAccess> {

    GitLabUserApplicationsUpdateGranularScopeAccessTest() {
        super(
                GitLabUserApplicationsUpdateGranularScopeAccess.class,
                GitLabUserApplicationsUpdateGranularScopeAccess::of,
                GitLabUserApplicationsUpdateGranularScopeAccess::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabApplicationsUpdateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabApplicationsUpdateGranularScopeAccess> {

    GitLabApplicationsUpdateGranularScopeAccessTest() {
        super(
                GitLabApplicationsUpdateGranularScopeAccess.class,
                GitLabApplicationsUpdateGranularScopeAccess::of,
                GitLabApplicationsUpdateGranularScopeAccess::value,
                "unknown-value");
    }
}

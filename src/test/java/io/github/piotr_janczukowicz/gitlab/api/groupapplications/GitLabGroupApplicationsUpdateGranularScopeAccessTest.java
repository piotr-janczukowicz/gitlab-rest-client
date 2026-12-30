package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupApplicationsUpdateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabGroupApplicationsUpdateGranularScopeAccess> {

    GitLabGroupApplicationsUpdateGranularScopeAccessTest() {
        super(
                GitLabGroupApplicationsUpdateGranularScopeAccess.class,
                GitLabGroupApplicationsUpdateGranularScopeAccess::of,
                GitLabGroupApplicationsUpdateGranularScopeAccess::value,
                "unknown-value");
    }
}

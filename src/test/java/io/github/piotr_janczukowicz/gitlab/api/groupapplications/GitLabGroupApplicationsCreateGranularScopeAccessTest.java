package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupApplicationsCreateGranularScopeAccessTest
        extends AbstractClosedStringEnumTest<GitLabGroupApplicationsCreateGranularScopeAccess> {

    GitLabGroupApplicationsCreateGranularScopeAccessTest() {
        super(
                GitLabGroupApplicationsCreateGranularScopeAccess.class,
                GitLabGroupApplicationsCreateGranularScopeAccess::of,
                GitLabGroupApplicationsCreateGranularScopeAccess::value,
                "unknown-value");
    }
}

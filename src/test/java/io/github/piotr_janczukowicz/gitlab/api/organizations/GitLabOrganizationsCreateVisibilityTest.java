package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationsCreateVisibilityTest
        extends AbstractClosedStringEnumTest<GitLabOrganizationsCreateVisibility> {

    GitLabOrganizationsCreateVisibilityTest() {
        super(
                GitLabOrganizationsCreateVisibility.class,
                GitLabOrganizationsCreateVisibility::of,
                GitLabOrganizationsCreateVisibility::value,
                "unknown-value");
    }
}

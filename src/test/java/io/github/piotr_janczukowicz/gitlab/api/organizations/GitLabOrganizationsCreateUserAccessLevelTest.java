package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationsCreateUserAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabOrganizationsCreateUserAccessLevel> {

    GitLabOrganizationsCreateUserAccessLevelTest() {
        super(
                GitLabOrganizationsCreateUserAccessLevel.class,
                GitLabOrganizationsCreateUserAccessLevel::of,
                GitLabOrganizationsCreateUserAccessLevel::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationsUpdateUserAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabOrganizationsUpdateUserAccessLevel> {

    GitLabOrganizationsUpdateUserAccessLevelTest() {
        super(
                GitLabOrganizationsUpdateUserAccessLevel.class,
                GitLabOrganizationsUpdateUserAccessLevel::of,
                GitLabOrganizationsUpdateUserAccessLevel::value,
                "unknown-value");
    }
}

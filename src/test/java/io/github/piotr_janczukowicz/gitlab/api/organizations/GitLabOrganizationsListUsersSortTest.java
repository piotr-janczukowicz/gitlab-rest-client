package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationsListUsersSortTest extends AbstractClosedStringEnumTest<GitLabOrganizationsListUsersSort> {

    GitLabOrganizationsListUsersSortTest() {
        super(
                GitLabOrganizationsListUsersSort.class,
                GitLabOrganizationsListUsersSort::of,
                GitLabOrganizationsListUsersSort::value,
                "unknown-value");
    }
}

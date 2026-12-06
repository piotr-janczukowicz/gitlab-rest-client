package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationsListUsersOrderByTest
        extends AbstractClosedStringEnumTest<GitLabOrganizationsListUsersOrderBy> {

    GitLabOrganizationsListUsersOrderByTest() {
        super(
                GitLabOrganizationsListUsersOrderBy.class,
                GitLabOrganizationsListUsersOrderBy::of,
                GitLabOrganizationsListUsersOrderBy::value,
                "unknown-value");
    }
}

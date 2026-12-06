package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersListMembershipsTypeTest extends AbstractClosedStringEnumTest<GitLabUsersListMembershipsType> {

    GitLabUsersListMembershipsTypeTest() {
        super(
                GitLabUsersListMembershipsType.class,
                GitLabUsersListMembershipsType::of,
                GitLabUsersListMembershipsType::value,
                "unknown-value");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupMemberRolesCreateGroupBaseAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupMemberRolesCreateGroupBaseAccessLevel, Integer> {

    GitLabGroupMemberRolesCreateGroupBaseAccessLevelTest() {
        super(
                GitLabGroupMemberRolesCreateGroupBaseAccessLevel.class,
                GitLabGroupMemberRolesCreateGroupBaseAccessLevel::of,
                GitLabGroupMemberRolesCreateGroupBaseAccessLevel::value,
                -12_345);
    }
}

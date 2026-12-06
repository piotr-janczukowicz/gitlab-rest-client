package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupMemberRolesCreateBaseAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupMemberRolesCreateBaseAccessLevel, Integer> {

    GitLabGroupMemberRolesCreateBaseAccessLevelTest() {
        super(
                GitLabGroupMemberRolesCreateBaseAccessLevel.class,
                GitLabGroupMemberRolesCreateBaseAccessLevel::of,
                GitLabGroupMemberRolesCreateBaseAccessLevel::value,
                -12_345);
    }
}

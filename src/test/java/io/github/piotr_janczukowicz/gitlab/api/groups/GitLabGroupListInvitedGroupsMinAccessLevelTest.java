package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupListInvitedGroupsMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupListInvitedGroupsMinAccessLevel, Integer> {

    GitLabGroupListInvitedGroupsMinAccessLevelTest() {
        super(
                GitLabGroupListInvitedGroupsMinAccessLevel.class,
                GitLabGroupListInvitedGroupsMinAccessLevel::of,
                GitLabGroupListInvitedGroupsMinAccessLevel::value,
                -12_345);
    }
}

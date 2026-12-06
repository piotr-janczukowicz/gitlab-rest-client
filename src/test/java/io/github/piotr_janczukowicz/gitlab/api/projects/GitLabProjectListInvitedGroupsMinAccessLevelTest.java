package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectListInvitedGroupsMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectListInvitedGroupsMinAccessLevel, Integer> {

    GitLabProjectListInvitedGroupsMinAccessLevelTest() {
        super(
                GitLabProjectListInvitedGroupsMinAccessLevel.class,
                GitLabProjectListInvitedGroupsMinAccessLevel::of,
                GitLabProjectListInvitedGroupsMinAccessLevel::value,
                -12_345);
    }
}

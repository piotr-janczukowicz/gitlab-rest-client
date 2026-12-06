package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupInvitationsCreateAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupInvitationsCreateAccessLevel, Integer> {

    GitLabGroupInvitationsCreateAccessLevelTest() {
        super(
                GitLabGroupInvitationsCreateAccessLevel.class,
                GitLabGroupInvitationsCreateAccessLevel::of,
                GitLabGroupInvitationsCreateAccessLevel::value,
                -12_345);
    }
}

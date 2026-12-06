package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupInvitationsUpdateAccessLevelTest
        extends AbstractClosedEnumTest<GitLabGroupInvitationsUpdateAccessLevel, Integer> {

    GitLabGroupInvitationsUpdateAccessLevelTest() {
        super(
                GitLabGroupInvitationsUpdateAccessLevel.class,
                GitLabGroupInvitationsUpdateAccessLevel::of,
                GitLabGroupInvitationsUpdateAccessLevel::value,
                -12_345);
    }
}

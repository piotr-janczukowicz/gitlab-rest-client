package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectInvitationsUpdateAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectInvitationsUpdateAccessLevel, Integer> {

    GitLabProjectInvitationsUpdateAccessLevelTest() {
        super(
                GitLabProjectInvitationsUpdateAccessLevel.class,
                GitLabProjectInvitationsUpdateAccessLevel::of,
                GitLabProjectInvitationsUpdateAccessLevel::value,
                -12_345);
    }
}

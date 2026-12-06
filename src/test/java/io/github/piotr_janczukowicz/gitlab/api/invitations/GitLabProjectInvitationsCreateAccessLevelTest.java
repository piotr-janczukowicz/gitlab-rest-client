package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabProjectInvitationsCreateAccessLevelTest
        extends AbstractClosedEnumTest<GitLabProjectInvitationsCreateAccessLevel, Integer> {

    GitLabProjectInvitationsCreateAccessLevelTest() {
        super(
                GitLabProjectInvitationsCreateAccessLevel.class,
                GitLabProjectInvitationsCreateAccessLevel::of,
                GitLabProjectInvitationsCreateAccessLevel::value,
                -12_345);
    }
}

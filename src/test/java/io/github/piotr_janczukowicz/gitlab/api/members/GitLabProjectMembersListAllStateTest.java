package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMembersListAllStateTest extends AbstractClosedStringEnumTest<GitLabProjectMembersListAllState> {

    GitLabProjectMembersListAllStateTest() {
        super(
                GitLabProjectMembersListAllState.class,
                GitLabProjectMembersListAllState::of,
                GitLabProjectMembersListAllState::value,
                "unknown-value");
    }
}

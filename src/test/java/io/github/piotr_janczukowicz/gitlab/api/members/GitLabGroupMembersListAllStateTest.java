package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMembersListAllStateTest extends AbstractClosedStringEnumTest<GitLabGroupMembersListAllState> {

    GitLabGroupMembersListAllStateTest() {
        super(
                GitLabGroupMembersListAllState.class,
                GitLabGroupMembersListAllState::of,
                GitLabGroupMembersListAllState::value,
                "unknown-value");
    }
}

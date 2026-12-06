package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMembersStateTest extends AbstractClosedStringEnumTest<GitLabGroupMembersState> {

    GitLabGroupMembersStateTest() {
        super(
                GitLabGroupMembersState.class,
                GitLabGroupMembersState::of,
                GitLabGroupMembersState::value,
                "unknown-value");
    }
}

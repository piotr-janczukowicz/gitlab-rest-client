package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersCreateRunnerAccessLevelTest extends AbstractClosedStringEnumTest<GitLabUsersCreateRunnerAccessLevel> {

    GitLabUsersCreateRunnerAccessLevelTest() {
        super(
                GitLabUsersCreateRunnerAccessLevel.class,
                GitLabUsersCreateRunnerAccessLevel::of,
                GitLabUsersCreateRunnerAccessLevel::value,
                "unknown-value");
    }
}

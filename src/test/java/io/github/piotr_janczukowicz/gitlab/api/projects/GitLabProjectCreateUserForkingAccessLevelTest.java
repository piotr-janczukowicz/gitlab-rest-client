package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserForkingAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserForkingAccessLevel> {

    GitLabProjectCreateUserForkingAccessLevelTest() {
        super(
                GitLabProjectCreateUserForkingAccessLevel.class,
                GitLabProjectCreateUserForkingAccessLevel::of,
                GitLabProjectCreateUserForkingAccessLevel::value,
                "unknown-value");
    }
}

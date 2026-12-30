package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserPagesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserPagesAccessLevel> {

    GitLabProjectCreateUserPagesAccessLevelTest() {
        super(
                GitLabProjectCreateUserPagesAccessLevel.class,
                GitLabProjectCreateUserPagesAccessLevel::of,
                GitLabProjectCreateUserPagesAccessLevel::value,
                "unknown-value");
    }
}

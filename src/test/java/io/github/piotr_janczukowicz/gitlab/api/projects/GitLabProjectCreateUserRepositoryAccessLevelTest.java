package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserRepositoryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserRepositoryAccessLevel> {

    GitLabProjectCreateUserRepositoryAccessLevelTest() {
        super(
                GitLabProjectCreateUserRepositoryAccessLevel.class,
                GitLabProjectCreateUserRepositoryAccessLevel::of,
                GitLabProjectCreateUserRepositoryAccessLevel::value,
                "unknown-value");
    }
}

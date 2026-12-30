package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateRepositoryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateRepositoryAccessLevel> {

    GitLabProjectUpdateRepositoryAccessLevelTest() {
        super(
                GitLabProjectUpdateRepositoryAccessLevel.class,
                GitLabProjectUpdateRepositoryAccessLevel::of,
                GitLabProjectUpdateRepositoryAccessLevel::value,
                "unknown-value");
    }
}

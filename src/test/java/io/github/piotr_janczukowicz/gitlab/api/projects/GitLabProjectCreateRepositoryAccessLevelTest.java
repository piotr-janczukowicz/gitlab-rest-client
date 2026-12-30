package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateRepositoryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateRepositoryAccessLevel> {

    GitLabProjectCreateRepositoryAccessLevelTest() {
        super(
                GitLabProjectCreateRepositoryAccessLevel.class,
                GitLabProjectCreateRepositoryAccessLevel::of,
                GitLabProjectCreateRepositoryAccessLevel::value,
                "unknown-value");
    }
}

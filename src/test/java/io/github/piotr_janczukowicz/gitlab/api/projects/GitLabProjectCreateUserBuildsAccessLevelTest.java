package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserBuildsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserBuildsAccessLevel> {

    GitLabProjectCreateUserBuildsAccessLevelTest() {
        super(
                GitLabProjectCreateUserBuildsAccessLevel.class,
                GitLabProjectCreateUserBuildsAccessLevel::of,
                GitLabProjectCreateUserBuildsAccessLevel::value,
                "unknown-value");
    }
}

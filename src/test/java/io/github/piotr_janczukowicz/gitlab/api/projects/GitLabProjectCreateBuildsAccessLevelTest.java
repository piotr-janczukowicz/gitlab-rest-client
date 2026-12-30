package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateBuildsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateBuildsAccessLevel> {

    GitLabProjectCreateBuildsAccessLevelTest() {
        super(
                GitLabProjectCreateBuildsAccessLevel.class,
                GitLabProjectCreateBuildsAccessLevel::of,
                GitLabProjectCreateBuildsAccessLevel::value,
                "unknown-value");
    }
}

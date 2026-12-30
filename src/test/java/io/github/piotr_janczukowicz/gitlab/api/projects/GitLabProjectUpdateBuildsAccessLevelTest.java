package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateBuildsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateBuildsAccessLevel> {

    GitLabProjectUpdateBuildsAccessLevelTest() {
        super(
                GitLabProjectUpdateBuildsAccessLevel.class,
                GitLabProjectUpdateBuildsAccessLevel::of,
                GitLabProjectUpdateBuildsAccessLevel::value,
                "unknown-value");
    }
}

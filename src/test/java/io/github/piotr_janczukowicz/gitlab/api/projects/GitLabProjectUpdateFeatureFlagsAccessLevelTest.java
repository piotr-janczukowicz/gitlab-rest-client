package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateFeatureFlagsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateFeatureFlagsAccessLevel> {

    GitLabProjectUpdateFeatureFlagsAccessLevelTest() {
        super(
                GitLabProjectUpdateFeatureFlagsAccessLevel.class,
                GitLabProjectUpdateFeatureFlagsAccessLevel::of,
                GitLabProjectUpdateFeatureFlagsAccessLevel::value,
                "unknown-value");
    }
}

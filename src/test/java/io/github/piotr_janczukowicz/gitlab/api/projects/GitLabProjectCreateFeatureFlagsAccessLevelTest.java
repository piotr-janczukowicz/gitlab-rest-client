package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateFeatureFlagsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateFeatureFlagsAccessLevel> {

    GitLabProjectCreateFeatureFlagsAccessLevelTest() {
        super(
                GitLabProjectCreateFeatureFlagsAccessLevel.class,
                GitLabProjectCreateFeatureFlagsAccessLevel::of,
                GitLabProjectCreateFeatureFlagsAccessLevel::value,
                "unknown-value");
    }
}

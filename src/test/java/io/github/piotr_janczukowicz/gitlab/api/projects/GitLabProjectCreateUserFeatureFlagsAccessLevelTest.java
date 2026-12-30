package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserFeatureFlagsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserFeatureFlagsAccessLevel> {

    GitLabProjectCreateUserFeatureFlagsAccessLevelTest() {
        super(
                GitLabProjectCreateUserFeatureFlagsAccessLevel.class,
                GitLabProjectCreateUserFeatureFlagsAccessLevel::of,
                GitLabProjectCreateUserFeatureFlagsAccessLevel::value,
                "unknown-value");
    }
}

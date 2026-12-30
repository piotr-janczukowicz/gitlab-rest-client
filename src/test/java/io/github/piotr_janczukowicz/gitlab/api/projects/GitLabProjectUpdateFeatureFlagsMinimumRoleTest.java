package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateFeatureFlagsMinimumRoleTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateFeatureFlagsMinimumRole> {

    GitLabProjectUpdateFeatureFlagsMinimumRoleTest() {
        super(
                GitLabProjectUpdateFeatureFlagsMinimumRole.class,
                GitLabProjectUpdateFeatureFlagsMinimumRole::of,
                GitLabProjectUpdateFeatureFlagsMinimumRole::value,
                "unknown-value");
    }
}

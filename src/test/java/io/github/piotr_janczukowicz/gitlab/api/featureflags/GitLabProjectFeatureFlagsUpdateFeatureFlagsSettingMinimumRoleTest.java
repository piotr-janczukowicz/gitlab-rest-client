package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRoleTest
        extends AbstractClosedStringEnumTest<GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole> {

    GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRoleTest() {
        super(
                GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole.class,
                GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole::of,
                GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole::value,
                "unknown-value");
    }
}

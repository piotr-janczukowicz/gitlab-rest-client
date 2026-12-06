package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectEnvironmentsCreateAutoStopSettingTest
        extends AbstractClosedStringEnumTest<GitLabProjectEnvironmentsCreateAutoStopSetting> {

    GitLabProjectEnvironmentsCreateAutoStopSettingTest() {
        super(
                GitLabProjectEnvironmentsCreateAutoStopSetting.class,
                GitLabProjectEnvironmentsCreateAutoStopSetting::of,
                GitLabProjectEnvironmentsCreateAutoStopSetting::value,
                "unknown-value");
    }
}

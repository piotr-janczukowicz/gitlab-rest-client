package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectEnvironmentsUpdateAutoStopSettingTest
        extends AbstractClosedStringEnumTest<GitLabProjectEnvironmentsUpdateAutoStopSetting> {

    GitLabProjectEnvironmentsUpdateAutoStopSettingTest() {
        super(
                GitLabProjectEnvironmentsUpdateAutoStopSetting.class,
                GitLabProjectEnvironmentsUpdateAutoStopSetting::of,
                GitLabProjectEnvironmentsUpdateAutoStopSetting::value,
                "unknown-value");
    }
}

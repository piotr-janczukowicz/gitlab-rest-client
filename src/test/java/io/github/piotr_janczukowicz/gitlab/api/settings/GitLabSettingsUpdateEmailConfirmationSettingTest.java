package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateEmailConfirmationSettingTest
        extends AbstractClosedStringEnumTest<GitLabSettingsUpdateEmailConfirmationSetting> {

    GitLabSettingsUpdateEmailConfirmationSettingTest() {
        super(
                GitLabSettingsUpdateEmailConfirmationSetting.class,
                GitLabSettingsUpdateEmailConfirmationSetting::of,
                GitLabSettingsUpdateEmailConfirmationSetting::value,
                "unknown-value");
    }
}

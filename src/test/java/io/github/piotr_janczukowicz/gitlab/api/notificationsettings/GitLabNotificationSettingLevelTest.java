package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabNotificationSettingLevelTest extends AbstractOpenStringEnumTest<GitLabNotificationSettingLevel> {

    GitLabNotificationSettingLevelTest() {
        super(
                GitLabNotificationSettingLevel.class,
                GitLabNotificationSettingLevel::of,
                GitLabNotificationSettingLevel::value,
                "unknown-value",
                GitLabNotificationSettingLevel.UNRECOGNIZED);
    }
}

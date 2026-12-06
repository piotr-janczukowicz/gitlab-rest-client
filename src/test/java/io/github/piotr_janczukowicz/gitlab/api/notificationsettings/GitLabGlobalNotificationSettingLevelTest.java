package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGlobalNotificationSettingLevelTest
        extends AbstractOpenStringEnumTest<GitLabGlobalNotificationSettingLevel> {

    GitLabGlobalNotificationSettingLevelTest() {
        super(
                GitLabGlobalNotificationSettingLevel.class,
                GitLabGlobalNotificationSettingLevel::of,
                GitLabGlobalNotificationSettingLevel::value,
                "unknown-value",
                GitLabGlobalNotificationSettingLevel.UNRECOGNIZED);
    }
}

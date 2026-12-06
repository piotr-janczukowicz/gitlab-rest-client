package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NotificationSettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGlobalNotificationSettingIsCopied() {
        final GitLabGlobalNotificationSetting fixture = NotificationSettingsCatalogFixtures.globalNotificationSetting();

        assertThat(GitLabGlobalNotificationSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotificationSettingsUpdatePayloadIsCopied() {
        final GitLabGroupNotificationSettingsUpdatePayload fixture =
                NotificationSettingsCatalogFixtures.groupNotificationSettingsUpdatePayload();

        assertThat(GitLabGroupNotificationSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceNotificationSettingsUpdatePayloadIsCopied() {
        final GitLabInstanceNotificationSettingsUpdatePayload fixture =
                NotificationSettingsCatalogFixtures.instanceNotificationSettingsUpdatePayload();

        assertThat(GitLabInstanceNotificationSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNotificationSettingIsCopied() {
        final GitLabNotificationSetting fixture = NotificationSettingsCatalogFixtures.notificationSetting();

        assertThat(GitLabNotificationSettingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotificationSettingsUpdatePayloadIsCopied() {
        final GitLabProjectNotificationSettingsUpdatePayload fixture =
                NotificationSettingsCatalogFixtures.projectNotificationSettingsUpdatePayload();

        assertThat(GitLabProjectNotificationSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

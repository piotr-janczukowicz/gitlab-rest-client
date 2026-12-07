package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGlobalNotificationSettingBuilder {

    private GitLabGlobalNotificationSettingLevel level;
    private Map<String, Object> events;
    private String notificationEmail;

    private GitLabGlobalNotificationSettingBuilder() {}

    public static GitLabGlobalNotificationSettingBuilder builder() {
        return new GitLabGlobalNotificationSettingBuilder();
    }

    public static GitLabGlobalNotificationSettingBuilder builder(final GitLabGlobalNotificationSetting from) {
        return new GitLabGlobalNotificationSettingBuilder()
                .level(from.level())
                .events(from.events())
                .notificationEmail(from.notificationEmail());
    }

    public GitLabGlobalNotificationSettingBuilder level(final GitLabGlobalNotificationSettingLevel level) {
        this.level = level;
        return this;
    }

    public GitLabGlobalNotificationSettingBuilder events(final Map<String, Object> events) {
        this.events = events;
        return this;
    }

    public GitLabGlobalNotificationSettingBuilder notificationEmail(final String notificationEmail) {
        this.notificationEmail = notificationEmail;
        return this;
    }

    public GitLabGlobalNotificationSetting build() {
        return new GitLabGlobalNotificationSetting(level, events, notificationEmail);
    }
}

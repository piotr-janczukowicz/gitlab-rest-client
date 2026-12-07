package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabNotificationSettingBuilder {

    private GitLabNotificationSettingLevel level;
    private Map<String, Object> events;

    private GitLabNotificationSettingBuilder() {}

    public static GitLabNotificationSettingBuilder builder() {
        return new GitLabNotificationSettingBuilder();
    }

    public static GitLabNotificationSettingBuilder builder(final GitLabNotificationSetting from) {
        return new GitLabNotificationSettingBuilder()
                .level(from.level())
                .events(from.events());
    }

    public GitLabNotificationSettingBuilder level(final GitLabNotificationSettingLevel level) {
        this.level = level;
        return this;
    }

    public GitLabNotificationSettingBuilder events(final Map<String, Object> events) {
        this.events = events;
        return this;
    }

    public GitLabNotificationSetting build() {
        return new GitLabNotificationSetting(level, events);
    }
}

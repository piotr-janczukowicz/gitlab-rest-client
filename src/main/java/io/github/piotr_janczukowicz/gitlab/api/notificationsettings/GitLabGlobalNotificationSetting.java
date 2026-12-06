package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlobalNotificationSetting(
        @Nullable GitLabGlobalNotificationSettingLevel level,
        @Nullable String events,
        @Nullable String notificationEmail) {}

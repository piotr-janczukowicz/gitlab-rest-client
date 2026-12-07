package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlobalNotificationSetting(
        @Nullable GitLabGlobalNotificationSettingLevel level,

        @Nullable Map<String, Object> events,
        @Nullable String notificationEmail) {}

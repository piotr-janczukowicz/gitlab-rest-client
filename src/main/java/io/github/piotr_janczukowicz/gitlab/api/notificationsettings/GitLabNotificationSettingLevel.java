package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabNotificationSettingLevel {
    GLOBAL("global"),
    WATCH("watch"),
    PARTICIPATING("participating"),
    MENTION("mention"),
    DISABLED("disabled"),
    CUSTOM("custom"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabNotificationSettingLevel> VALUE_INDEX =
            EnumUtils.index(GitLabNotificationSettingLevel.class, GitLabNotificationSettingLevel::value);

    private final String value;

    GitLabNotificationSettingLevel(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabNotificationSettingLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

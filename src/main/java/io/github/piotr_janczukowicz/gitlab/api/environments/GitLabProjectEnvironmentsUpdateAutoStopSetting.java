package io.github.piotr_janczukowicz.gitlab.api.environments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectEnvironmentsUpdateAutoStopSetting {
    ALWAYS("always"),
    WITH_ACTION("with_action");

    private static final EnumUtils.ValueIndex<GitLabProjectEnvironmentsUpdateAutoStopSetting> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectEnvironmentsUpdateAutoStopSetting.class,
                    GitLabProjectEnvironmentsUpdateAutoStopSetting::value);

    private final String value;

    GitLabProjectEnvironmentsUpdateAutoStopSetting(final String value) {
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
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectEnvironmentsUpdateAutoStopSetting of(final String value) {
        return VALUE_INDEX.require(value, "project environments update auto stop setting");
    }
}

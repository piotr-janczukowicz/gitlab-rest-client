package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateEmailConfirmationSetting {
    OFF("off"),
    SOFT("soft"),
    HARD("hard");

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateEmailConfirmationSetting> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSettingsUpdateEmailConfirmationSetting.class,
                    GitLabSettingsUpdateEmailConfirmationSetting::value);

    private final String value;

    GitLabSettingsUpdateEmailConfirmationSetting(final String value) {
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
    public static GitLabSettingsUpdateEmailConfirmationSetting of(final String value) {
        return VALUE_INDEX.require(value, "settings update email confirmation setting");
    }
}

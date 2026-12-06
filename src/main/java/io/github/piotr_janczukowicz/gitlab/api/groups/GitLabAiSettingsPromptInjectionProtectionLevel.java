package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAiSettingsPromptInjectionProtectionLevel {
    LOG_ONLY("log_only"),
    NO_CHECKS("no_checks"),
    INTERRUPT("interrupt"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiSettingsPromptInjectionProtectionLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabAiSettingsPromptInjectionProtectionLevel.class,
                    GitLabAiSettingsPromptInjectionProtectionLevel::value);

    private final String value;

    GitLabAiSettingsPromptInjectionProtectionLevel(final String value) {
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
    public static GitLabAiSettingsPromptInjectionProtectionLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

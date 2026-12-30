package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel {
    NO_CHECKS("no_checks"),
    LOG_ONLY("log_only"),
    INTERRUPT("interrupt");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel.class,
                    GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel::value);

    private final String value;

    GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel(final String value) {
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
    public static GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel of(final String value) {
        return VALUE_INDEX.require(value, "group update ai settings attributes prompt injection protection level");
    }
}

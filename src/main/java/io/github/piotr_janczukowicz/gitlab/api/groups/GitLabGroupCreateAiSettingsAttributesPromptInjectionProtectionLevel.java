package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel {
    NO_CHECKS("no_checks"),
    LOG_ONLY("log_only"),
    INTERRUPT("interrupt");

    private static final EnumUtils.ValueIndex<GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel.class,
                    GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel::value);

    private final String value;

    GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel(final String value) {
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
    public static GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel of(final String value) {
        return VALUE_INDEX.require(value, "group create ai settings attributes prompt injection protection level");
    }
}

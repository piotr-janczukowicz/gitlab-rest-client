package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync {
    N_30(30),
    N_40(40),
    N_50(50);

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "group update ai settings attributes minimum access level execute async");
    }
}

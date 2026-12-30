package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateToolApprovalForSessionAvailability {
    DEFAULT_ON("default_on"),
    DEFAULT_OFF("default_off"),
    NEVER_ON("never_on");

    private static final EnumUtils.ValueIndex<GitLabGroupCreateToolApprovalForSessionAvailability> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupCreateToolApprovalForSessionAvailability.class,
                    GitLabGroupCreateToolApprovalForSessionAvailability::value);

    private final String value;

    GitLabGroupCreateToolApprovalForSessionAvailability(final String value) {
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
    public static GitLabGroupCreateToolApprovalForSessionAvailability of(final String value) {
        return VALUE_INDEX.require(value, "group create tool approval for session availability");
    }
}

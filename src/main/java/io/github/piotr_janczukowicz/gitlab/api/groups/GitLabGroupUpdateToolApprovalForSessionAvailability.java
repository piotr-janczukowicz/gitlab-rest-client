package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateToolApprovalForSessionAvailability {
    DEFAULT_ON("default_on"),
    DEFAULT_OFF("default_off"),
    NEVER_ON("never_on");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateToolApprovalForSessionAvailability> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupUpdateToolApprovalForSessionAvailability.class,
                    GitLabGroupUpdateToolApprovalForSessionAvailability::value);

    private final String value;

    GitLabGroupUpdateToolApprovalForSessionAvailability(final String value) {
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
    public static GitLabGroupUpdateToolApprovalForSessionAvailability of(final String value) {
        return VALUE_INDEX.require(value, "group update tool approval for session availability");
    }
}

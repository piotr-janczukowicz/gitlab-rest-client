package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateDuoAvailability {
    ALWAYS_ON("always_on"),
    DEFAULT_ON("default_on"),
    DEFAULT_OFF("default_off"),
    NEVER_ON("never_on");

    private static final EnumUtils.ValueIndex<GitLabGroupCreateDuoAvailability> VALUE_INDEX =
            EnumUtils.index(GitLabGroupCreateDuoAvailability.class, GitLabGroupCreateDuoAvailability::value);

    private final String value;

    GitLabGroupCreateDuoAvailability(final String value) {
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
    public static GitLabGroupCreateDuoAvailability of(final String value) {
        return VALUE_INDEX.require(value, "group create duo availability");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.environments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectEnvironmentsListStates {
    STOPPED("stopped"),
    STOPPING("stopping"),
    AVAILABLE("available");

    private static final EnumUtils.ValueIndex<GitLabProjectEnvironmentsListStates> VALUE_INDEX =
            EnumUtils.index(GitLabProjectEnvironmentsListStates.class, GitLabProjectEnvironmentsListStates::value);

    private final String value;

    GitLabProjectEnvironmentsListStates(final String value) {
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
    public static GitLabProjectEnvironmentsListStates of(final String value) {
        return VALUE_INDEX.require(value, "project environments list states");
    }
}

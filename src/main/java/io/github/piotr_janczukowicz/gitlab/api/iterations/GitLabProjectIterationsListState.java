package io.github.piotr_janczukowicz.gitlab.api.iterations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIterationsListState {
    OPENED("opened"),
    UPCOMING("upcoming"),
    STARTED("started"),
    CURRENT("current"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabProjectIterationsListState> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIterationsListState.class, GitLabProjectIterationsListState::value);

    private final String value;

    GitLabProjectIterationsListState(final String value) {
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
    public static GitLabProjectIterationsListState of(final String value) {
        return VALUE_INDEX.require(value, "project iterations list state");
    }
}

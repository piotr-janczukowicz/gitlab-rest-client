package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupIterationsListState {
    OPENED("opened"),
    UPCOMING("upcoming"),
    STARTED("started"),
    CURRENT("current"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabGroupIterationsListState> VALUE_INDEX =
            EnumUtils.index(GitLabGroupIterationsListState.class, GitLabGroupIterationsListState::value);

    private final String value;

    GitLabGroupIterationsListState(final String value) {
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
    public static GitLabGroupIterationsListState of(final String value) {
        return VALUE_INDEX.require(value, "group iterations list state");
    }
}

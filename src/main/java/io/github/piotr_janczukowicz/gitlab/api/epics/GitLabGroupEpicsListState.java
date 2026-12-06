package io.github.piotr_janczukowicz.gitlab.api.epics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupEpicsListState {
    OPENED("opened"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabGroupEpicsListState> VALUE_INDEX =
            EnumUtils.index(GitLabGroupEpicsListState.class, GitLabGroupEpicsListState::value);

    private final String value;

    GitLabGroupEpicsListState(final String value) {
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
    public static GitLabGroupEpicsListState of(final String value) {
        return VALUE_INDEX.require(value, "group epics list state");
    }
}

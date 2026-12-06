package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupSearchListState {
    ALL("all"),
    OPENED("opened"),
    CLOSED("closed"),
    MERGED("merged");

    private static final EnumUtils.ValueIndex<GitLabGroupSearchListState> VALUE_INDEX =
            EnumUtils.index(GitLabGroupSearchListState.class, GitLabGroupSearchListState::value);

    private final String value;

    GitLabGroupSearchListState(final String value) {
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
    public static GitLabGroupSearchListState of(final String value) {
        return VALUE_INDEX.require(value, "group search list state");
    }
}

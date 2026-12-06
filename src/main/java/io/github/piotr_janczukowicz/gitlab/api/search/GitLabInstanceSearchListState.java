package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceSearchListState {
    ALL("all"),
    OPENED("opened"),
    CLOSED("closed"),
    MERGED("merged");

    private static final EnumUtils.ValueIndex<GitLabInstanceSearchListState> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceSearchListState.class, GitLabInstanceSearchListState::value);

    private final String value;

    GitLabInstanceSearchListState(final String value) {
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
    public static GitLabInstanceSearchListState of(final String value) {
        return VALUE_INDEX.require(value, "instance search list state");
    }
}

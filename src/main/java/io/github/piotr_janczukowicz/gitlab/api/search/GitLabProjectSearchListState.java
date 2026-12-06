package io.github.piotr_janczukowicz.gitlab.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSearchListState {
    ALL("all"),
    OPENED("opened"),
    CLOSED("closed"),
    MERGED("merged");

    private static final EnumUtils.ValueIndex<GitLabProjectSearchListState> VALUE_INDEX =
            EnumUtils.index(GitLabProjectSearchListState.class, GitLabProjectSearchListState::value);

    private final String value;

    GitLabProjectSearchListState(final String value) {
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
    public static GitLabProjectSearchListState of(final String value) {
        return VALUE_INDEX.require(value, "project search list state");
    }
}

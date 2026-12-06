package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceIssuesListState {
    OPENED("opened"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabInstanceIssuesListState> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceIssuesListState.class, GitLabInstanceIssuesListState::value);

    private final String value;

    GitLabInstanceIssuesListState(final String value) {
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
    public static GitLabInstanceIssuesListState of(final String value) {
        return VALUE_INDEX.require(value, "instance issues list state");
    }
}

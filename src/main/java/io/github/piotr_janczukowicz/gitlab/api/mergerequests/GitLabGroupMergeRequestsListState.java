package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMergeRequestsListState {
    OPENED("opened"),
    CLOSED("closed"),
    LOCKED("locked"),
    MERGED("merged"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabGroupMergeRequestsListState> VALUE_INDEX =
            EnumUtils.index(GitLabGroupMergeRequestsListState.class, GitLabGroupMergeRequestsListState::value);

    private final String value;

    GitLabGroupMergeRequestsListState(final String value) {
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
    public static GitLabGroupMergeRequestsListState of(final String value) {
        return VALUE_INDEX.require(value, "group merge requests list state");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsState {
    OPENED("opened"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsListWorkItemsState> VALUE_INDEX = EnumUtils.index(
            GitLabProjectWorkItemsListWorkItemsState.class, GitLabProjectWorkItemsListWorkItemsState::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsState(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsState of(final String value) {
        return VALUE_INDEX.require(value, "project work items list work items state");
    }
}

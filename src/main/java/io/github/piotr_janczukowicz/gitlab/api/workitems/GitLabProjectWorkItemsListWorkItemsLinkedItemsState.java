package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsLinkedItemsState {
    OPENED("opened"),
    CLOSED("closed");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsListWorkItemsLinkedItemsState> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectWorkItemsListWorkItemsLinkedItemsState.class,
                    GitLabProjectWorkItemsListWorkItemsLinkedItemsState::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsLinkedItemsState(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsLinkedItemsState of(final String value) {
        return VALUE_INDEX.require(value, "project work items list work items linked items state");
    }
}

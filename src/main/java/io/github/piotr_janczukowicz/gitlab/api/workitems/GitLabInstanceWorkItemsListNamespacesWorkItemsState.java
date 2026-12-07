package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsState {
    OPENED("opened"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsState> VALUE_INDEX =
            EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsState.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsState::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsState(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsState of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items state");
    }
}

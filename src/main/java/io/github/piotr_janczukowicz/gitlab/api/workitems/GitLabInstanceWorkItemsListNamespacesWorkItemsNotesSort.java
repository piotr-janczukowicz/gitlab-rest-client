package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort> VALUE_INDEX =
            EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items notes sort");
    }
}

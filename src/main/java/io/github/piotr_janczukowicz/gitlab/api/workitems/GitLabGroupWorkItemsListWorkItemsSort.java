package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsListWorkItemsSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsListWorkItemsSort> VALUE_INDEX =
            EnumUtils.index(GitLabGroupWorkItemsListWorkItemsSort.class, GitLabGroupWorkItemsListWorkItemsSort::value);

    private final String value;

    GitLabGroupWorkItemsListWorkItemsSort(final String value) {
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
    public static GitLabGroupWorkItemsListWorkItemsSort of(final String value) {
        return VALUE_INDEX.require(value, "group work items list work items sort");
    }
}

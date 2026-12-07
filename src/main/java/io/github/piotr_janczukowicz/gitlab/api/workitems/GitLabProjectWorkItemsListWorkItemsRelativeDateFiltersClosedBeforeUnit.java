package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit.class,
                    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit of(final String value) {
        return VALUE_INDEX.require(
                value, "project work items list work items relative date filters closed before unit");
    }
}

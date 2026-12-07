package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit.class,
                    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit of(final String value) {
        return VALUE_INDEX.require(value, "project work items list work items relative date filters due before unit");
    }
}

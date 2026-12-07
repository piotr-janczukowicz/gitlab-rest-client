package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit.class,
                    GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit::value);

    private final String value;

    GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit(final String value) {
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
    public static GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit of(final String value) {
        return VALUE_INDEX.require(value, "work items relative date filters created before unit");
    }
}

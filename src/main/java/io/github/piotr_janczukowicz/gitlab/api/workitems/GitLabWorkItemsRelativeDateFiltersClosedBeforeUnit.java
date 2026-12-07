package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit.class,
                    GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit::value);

    private final String value;

    GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit(final String value) {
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
    public static GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit of(final String value) {
        return VALUE_INDEX.require(value, "work items relative date filters closed before unit");
    }
}

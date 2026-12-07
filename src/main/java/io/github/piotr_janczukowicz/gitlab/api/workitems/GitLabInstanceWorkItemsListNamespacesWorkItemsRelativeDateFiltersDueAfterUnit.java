package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<
                    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit of(final String value) {
        return VALUE_INDEX.require(
                value, "instance work items list namespaces work items relative date filters due after unit");
    }
}

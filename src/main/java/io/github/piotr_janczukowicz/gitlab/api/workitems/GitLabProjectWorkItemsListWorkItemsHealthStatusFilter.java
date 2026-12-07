package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsListWorkItemsHealthStatusFilter {
    NONE("none"),
    ANY("any"),
    ON_TRACK("on_track"),
    NEEDS_ATTENTION("needs_attention"),
    AT_RISK("at_risk");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsListWorkItemsHealthStatusFilter> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectWorkItemsListWorkItemsHealthStatusFilter.class,
                    GitLabProjectWorkItemsListWorkItemsHealthStatusFilter::value);

    private final String value;

    GitLabProjectWorkItemsListWorkItemsHealthStatusFilter(final String value) {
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
    public static GitLabProjectWorkItemsListWorkItemsHealthStatusFilter of(final String value) {
        return VALUE_INDEX.require(value, "project work items list work items health status filter");
    }
}

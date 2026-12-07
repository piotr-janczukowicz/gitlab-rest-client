package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy {
    CLOSED_AT("closed_at"),
    ESCALATION_STATUS("escalation_status"),
    POPULARITY("popularity"),
    PRIORITY("priority"),
    RELATIVE_POSITION("relative_position"),
    SEVERITY("severity"),
    UPDATED_AT("updated_at"),
    CREATED_AT("created_at"),
    TITLE("title"),
    HEALTH_STATUS("health_status"),
    LABEL_PRIORITY("label_priority"),
    BLOCKING_ISSUES("blocking_issues"),
    MILESTONE_DUE("milestone_due"),
    START_DATE("start_date"),
    DUE_DATE("due_date"),
    STATUS("status"),
    WEIGHT("weight");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items order by");
    }
}

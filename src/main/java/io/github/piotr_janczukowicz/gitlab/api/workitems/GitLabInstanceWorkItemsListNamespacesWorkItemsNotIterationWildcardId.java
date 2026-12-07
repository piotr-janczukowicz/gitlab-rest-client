package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId {
    NONE("None"),
    ANY("Any"),
    CURRENT("Current");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items not iteration wildcard id");
    }
}

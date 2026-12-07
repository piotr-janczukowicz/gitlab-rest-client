package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId {
    NONE("None"),
    ANY("Any");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items weight wildcard id");
    }
}

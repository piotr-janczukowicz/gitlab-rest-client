package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsListWorkItemsParentWildcardId {
    NONE("None"),
    ANY("Any");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsListWorkItemsParentWildcardId> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupWorkItemsListWorkItemsParentWildcardId.class,
                    GitLabGroupWorkItemsListWorkItemsParentWildcardId::value);

    private final String value;

    GitLabGroupWorkItemsListWorkItemsParentWildcardId(final String value) {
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
    public static GitLabGroupWorkItemsListWorkItemsParentWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "group work items list work items parent wildcard id");
    }
}

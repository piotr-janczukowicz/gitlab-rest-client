package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsListWorkItemsWeightWildcardId {
    NONE("None"),
    ANY("Any");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsListWorkItemsWeightWildcardId> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupWorkItemsListWorkItemsWeightWildcardId.class,
                    GitLabGroupWorkItemsListWorkItemsWeightWildcardId::value);

    private final String value;

    GitLabGroupWorkItemsListWorkItemsWeightWildcardId(final String value) {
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
    public static GitLabGroupWorkItemsListWorkItemsWeightWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "group work items list work items weight wildcard id");
    }
}

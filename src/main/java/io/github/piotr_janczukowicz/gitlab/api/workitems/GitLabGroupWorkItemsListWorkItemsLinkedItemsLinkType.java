package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType {
    RELATES_TO("relates_to"),
    BLOCKS("blocks"),
    IS_BLOCKED_BY("is_blocked_by");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.class,
                    GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType::value);

    private final String value;

    GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType(final String value) {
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
    public static GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType of(final String value) {
        return VALUE_INDEX.require(value, "group work items list work items linked items link type");
    }
}

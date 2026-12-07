package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsLinkedWorkItemLinkType {
    RELATES_TO("relates_to"),
    BLOCKS("blocks"),
    IS_BLOCKED_BY("is_blocked_by"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsLinkedWorkItemLinkType> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemsLinkedWorkItemLinkType.class, GitLabWorkItemsLinkedWorkItemLinkType::value);

    private final String value;

    GitLabWorkItemsLinkedWorkItemLinkType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabWorkItemsLinkedWorkItemLinkType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

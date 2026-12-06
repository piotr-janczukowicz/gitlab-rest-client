package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListDescendantGroupsOrderBy {
    NAME("name"),
    PATH("path"),
    ID("id"),
    SIMILARITY("similarity");

    private static final EnumUtils.ValueIndex<GitLabGroupListDescendantGroupsOrderBy> VALUE_INDEX = EnumUtils.index(
            GitLabGroupListDescendantGroupsOrderBy.class, GitLabGroupListDescendantGroupsOrderBy::value);

    private final String value;

    GitLabGroupListDescendantGroupsOrderBy(final String value) {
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
    public static GitLabGroupListDescendantGroupsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "group list descendant groups order by");
    }
}

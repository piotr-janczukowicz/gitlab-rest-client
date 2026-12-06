package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListSharedOrderBy {
    NAME("name"),
    PATH("path"),
    ID("id"),
    SIMILARITY("similarity");

    private static final EnumUtils.ValueIndex<GitLabGroupListSharedOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabGroupListSharedOrderBy.class, GitLabGroupListSharedOrderBy::value);

    private final String value;

    GitLabGroupListSharedOrderBy(final String value) {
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
    public static GitLabGroupListSharedOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "group list shared order by");
    }
}

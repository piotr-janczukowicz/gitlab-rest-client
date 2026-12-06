package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListProjectsOrderBy {
    ID("id"),
    NAME("name"),
    PATH("path"),
    CREATED_AT("created_at"),
    UPDATED_AT("updated_at"),
    LAST_ACTIVITY_AT("last_activity_at"),
    SIMILARITY("similarity"),
    STAR_COUNT("star_count");

    private static final EnumUtils.ValueIndex<GitLabGroupListProjectsOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabGroupListProjectsOrderBy.class, GitLabGroupListProjectsOrderBy::value);

    private final String value;

    GitLabGroupListProjectsOrderBy(final String value) {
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
    public static GitLabGroupListProjectsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "group list projects order by");
    }
}

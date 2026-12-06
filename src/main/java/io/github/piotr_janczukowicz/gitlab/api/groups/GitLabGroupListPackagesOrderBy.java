package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListPackagesOrderBy {
    CREATED_AT("created_at"),
    NAME("name"),
    VERSION("version"),
    TYPE("type"),
    PROJECT_PATH("project_path");

    private static final EnumUtils.ValueIndex<GitLabGroupListPackagesOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabGroupListPackagesOrderBy.class, GitLabGroupListPackagesOrderBy::value);

    private final String value;

    GitLabGroupListPackagesOrderBy(final String value) {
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
    public static GitLabGroupListPackagesOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "group list packages order by");
    }
}

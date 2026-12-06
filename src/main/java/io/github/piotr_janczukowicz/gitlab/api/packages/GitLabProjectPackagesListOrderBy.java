package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesListOrderBy {
    CREATED_AT("created_at"),
    NAME("name"),
    VERSION("version"),
    TYPE("type");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesListOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabProjectPackagesListOrderBy.class, GitLabProjectPackagesListOrderBy::value);

    private final String value;

    GitLabProjectPackagesListOrderBy(final String value) {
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
    public static GitLabProjectPackagesListOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project packages list order by");
    }
}

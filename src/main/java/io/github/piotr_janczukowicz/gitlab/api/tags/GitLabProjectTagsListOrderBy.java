package io.github.piotr_janczukowicz.gitlab.api.tags;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectTagsListOrderBy {
    NAME("name"),
    UPDATED("updated"),
    VERSION("version");

    private static final EnumUtils.ValueIndex<GitLabProjectTagsListOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabProjectTagsListOrderBy.class, GitLabProjectTagsListOrderBy::value);

    private final String value;

    GitLabProjectTagsListOrderBy(final String value) {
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
    public static GitLabProjectTagsListOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project tags list order by");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectRepositoriesListContributorsOrderBy {
    EMAIL("email"),
    NAME("name"),
    COMMITS("commits");

    private static final EnumUtils.ValueIndex<GitLabProjectRepositoriesListContributorsOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectRepositoriesListContributorsOrderBy.class,
                    GitLabProjectRepositoriesListContributorsOrderBy::value);

    private final String value;

    GitLabProjectRepositoriesListContributorsOrderBy(final String value) {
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
    public static GitLabProjectRepositoriesListContributorsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project repositories list contributors order by");
    }
}

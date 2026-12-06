package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectRepositoriesListContributorsSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabProjectRepositoriesListContributorsSort> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectRepositoriesListContributorsSort.class,
                    GitLabProjectRepositoriesListContributorsSort::value);

    private final String value;

    GitLabProjectRepositoriesListContributorsSort(final String value) {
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
    public static GitLabProjectRepositoriesListContributorsSort of(final String value) {
        return VALUE_INDEX.require(value, "project repositories list contributors sort");
    }
}

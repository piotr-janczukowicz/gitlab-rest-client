package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserStarredProjectsListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabUserStarredProjectsListSort> VALUE_INDEX =
            EnumUtils.index(GitLabUserStarredProjectsListSort.class, GitLabUserStarredProjectsListSort::value);

    private final String value;

    GitLabUserStarredProjectsListSort(final String value) {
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
    public static GitLabUserStarredProjectsListSort of(final String value) {
        return VALUE_INDEX.require(value, "user starred projects list sort");
    }
}

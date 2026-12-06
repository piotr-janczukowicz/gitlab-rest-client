package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectForksListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabProjectForksListSort> VALUE_INDEX =
            EnumUtils.index(GitLabProjectForksListSort.class, GitLabProjectForksListSort::value);

    private final String value;

    GitLabProjectForksListSort(final String value) {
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
    public static GitLabProjectForksListSort of(final String value) {
        return VALUE_INDEX.require(value, "project forks list sort");
    }
}

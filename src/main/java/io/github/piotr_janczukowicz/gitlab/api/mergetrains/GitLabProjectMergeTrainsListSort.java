package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMergeTrainsListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabProjectMergeTrainsListSort> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMergeTrainsListSort.class, GitLabProjectMergeTrainsListSort::value);

    private final String value;

    GitLabProjectMergeTrainsListSort(final String value) {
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
    public static GitLabProjectMergeTrainsListSort of(final String value) {
        return VALUE_INDEX.require(value, "project merge trains list sort");
    }
}

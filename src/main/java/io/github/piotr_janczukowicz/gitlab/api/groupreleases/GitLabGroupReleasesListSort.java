package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupReleasesListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabGroupReleasesListSort> VALUE_INDEX =
            EnumUtils.index(GitLabGroupReleasesListSort.class, GitLabGroupReleasesListSort::value);

    private final String value;

    GitLabGroupReleasesListSort(final String value) {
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
    public static GitLabGroupReleasesListSort of(final String value) {
        return VALUE_INDEX.require(value, "group releases list sort");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceIssuesListSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabInstanceIssuesListSort> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceIssuesListSort.class, GitLabInstanceIssuesListSort::value);

    private final String value;

    GitLabInstanceIssuesListSort(final String value) {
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
    public static GitLabInstanceIssuesListSort of(final String value) {
        return VALUE_INDEX.require(value, "instance issues list sort");
    }
}

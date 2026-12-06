package io.github.piotr_janczukowicz.gitlab.api.branches;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectBranchesListSort {
    NAME_ASC("name_asc"),
    UPDATED_ASC("updated_asc"),
    UPDATED_DESC("updated_desc");

    private static final EnumUtils.ValueIndex<GitLabProjectBranchesListSort> VALUE_INDEX =
            EnumUtils.index(GitLabProjectBranchesListSort.class, GitLabProjectBranchesListSort::value);

    private final String value;

    GitLabProjectBranchesListSort(final String value) {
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
    public static GitLabProjectBranchesListSort of(final String value) {
        return VALUE_INDEX.require(value, "project branches list sort");
    }
}

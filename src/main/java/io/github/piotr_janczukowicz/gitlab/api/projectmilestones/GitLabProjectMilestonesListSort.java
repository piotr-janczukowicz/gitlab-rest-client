package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMilestonesListSort {
    DUE_DATE_ASC("due_date_asc"),
    DUE_DATE_DESC("due_date_desc"),
    START_DATE_ASC("start_date_asc"),
    START_DATE_DESC("start_date_desc"),
    NAME_ASC("name_asc"),
    NAME_DESC("name_desc"),
    CREATED_ASC("created_asc"),
    CREATED_DESC("created_desc"),
    UPDATED_ASC("updated_asc"),
    UPDATED_DESC("updated_desc");

    private static final EnumUtils.ValueIndex<GitLabProjectMilestonesListSort> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMilestonesListSort.class, GitLabProjectMilestonesListSort::value);

    private final String value;

    GitLabProjectMilestonesListSort(final String value) {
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
    public static GitLabProjectMilestonesListSort of(final String value) {
        return VALUE_INDEX.require(value, "project milestones list sort");
    }
}

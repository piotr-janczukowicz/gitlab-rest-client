package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMilestonesListState {
    ACTIVE("active"),
    CLOSED("closed"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabProjectMilestonesListState> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMilestonesListState.class, GitLabProjectMilestonesListState::value);

    private final String value;

    GitLabProjectMilestonesListState(final String value) {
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
    public static GitLabProjectMilestonesListState of(final String value) {
        return VALUE_INDEX.require(value, "project milestones list state");
    }
}

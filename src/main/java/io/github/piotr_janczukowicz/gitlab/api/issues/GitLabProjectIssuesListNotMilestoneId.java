package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesListNotMilestoneId {
    ANY("Any"),
    NONE("None"),
    UPCOMING("Upcoming"),
    STARTED("Started");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesListNotMilestoneId> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesListNotMilestoneId.class, GitLabProjectIssuesListNotMilestoneId::value);

    private final String value;

    GitLabProjectIssuesListNotMilestoneId(final String value) {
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
    public static GitLabProjectIssuesListNotMilestoneId of(final String value) {
        return VALUE_INDEX.require(value, "project issues list not milestone id");
    }
}

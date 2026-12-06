package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceIssuesListNotMilestoneId {
    ANY("Any"),
    NONE("None"),
    UPCOMING("Upcoming"),
    STARTED("Started");

    private static final EnumUtils.ValueIndex<GitLabInstanceIssuesListNotMilestoneId> VALUE_INDEX = EnumUtils.index(
            GitLabInstanceIssuesListNotMilestoneId.class, GitLabInstanceIssuesListNotMilestoneId::value);

    private final String value;

    GitLabInstanceIssuesListNotMilestoneId(final String value) {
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
    public static GitLabInstanceIssuesListNotMilestoneId of(final String value) {
        return VALUE_INDEX.require(value, "instance issues list not milestone id");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesListDueDate {
    EMPTY(""),
    N_0("0"),
    ANY("any"),
    TODAY("today"),
    TOMORROW("tomorrow"),
    OVERDUE("overdue"),
    WEEK("week"),
    MONTH("month"),
    NEXT_MONTH_AND_PREVIOUS_TWO_WEEKS("next_month_and_previous_two_weeks");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesListDueDate> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesListDueDate.class, GitLabProjectIssuesListDueDate::value);

    private final String value;

    GitLabProjectIssuesListDueDate(final String value) {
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
    public static GitLabProjectIssuesListDueDate of(final String value) {
        return VALUE_INDEX.require(value, "project issues list due date");
    }
}

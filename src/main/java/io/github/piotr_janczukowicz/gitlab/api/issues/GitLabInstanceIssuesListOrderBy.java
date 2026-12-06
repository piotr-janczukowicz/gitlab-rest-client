package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceIssuesListOrderBy {
    CREATED_AT("created_at"),
    DUE_DATE("due_date"),
    LABEL_PRIORITY("label_priority"),
    MILESTONE_DUE("milestone_due"),
    POPULARITY("popularity"),
    PRIORITY("priority"),
    RELATIVE_POSITION("relative_position"),
    TITLE("title"),
    UPDATED_AT("updated_at"),
    WEIGHT("weight");

    private static final EnumUtils.ValueIndex<GitLabInstanceIssuesListOrderBy> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceIssuesListOrderBy.class, GitLabInstanceIssuesListOrderBy::value);

    private final String value;

    GitLabInstanceIssuesListOrderBy(final String value) {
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
    public static GitLabInstanceIssuesListOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "instance issues list order by");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDeploymentsListMergeRequestsOrderBy {
    CREATED_AT("created_at"),
    LABEL_PRIORITY("label_priority"),
    MILESTONE_DUE("milestone_due"),
    POPULARITY("popularity"),
    PRIORITY("priority"),
    TITLE("title"),
    UPDATED_AT("updated_at"),
    MERGED_AT("merged_at");

    private static final EnumUtils.ValueIndex<GitLabProjectDeploymentsListMergeRequestsOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectDeploymentsListMergeRequestsOrderBy.class,
                    GitLabProjectDeploymentsListMergeRequestsOrderBy::value);

    private final String value;

    GitLabProjectDeploymentsListMergeRequestsOrderBy(final String value) {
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
    public static GitLabProjectDeploymentsListMergeRequestsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project deployments list merge requests order by");
    }
}

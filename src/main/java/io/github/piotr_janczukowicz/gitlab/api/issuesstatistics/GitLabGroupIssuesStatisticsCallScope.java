package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupIssuesStatisticsCallScope {
    CREATED_BY_ME_DASHED("created-by-me"),
    ASSIGNED_TO_ME_DASHED("assigned-to-me"),
    CREATED_BY_ME("created_by_me"),
    ASSIGNED_TO_ME("assigned_to_me"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabGroupIssuesStatisticsCallScope> VALUE_INDEX =
            EnumUtils.index(GitLabGroupIssuesStatisticsCallScope.class, GitLabGroupIssuesStatisticsCallScope::value);

    private final String value;

    GitLabGroupIssuesStatisticsCallScope(final String value) {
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
    public static GitLabGroupIssuesStatisticsCallScope of(final String value) {
        return VALUE_INDEX.require(value, "group issues statistics call scope");
    }
}

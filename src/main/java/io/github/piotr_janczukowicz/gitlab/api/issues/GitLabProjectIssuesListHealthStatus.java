package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesListHealthStatus {
    ON_TRACK("on_track"),
    NEEDS_ATTENTION("needs_attention"),
    AT_RISK("at_risk"),
    NONE("none"),
    ANY("any");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesListHealthStatus> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesListHealthStatus.class, GitLabProjectIssuesListHealthStatus::value);

    private final String value;

    GitLabProjectIssuesListHealthStatus(final String value) {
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
    public static GitLabProjectIssuesListHealthStatus of(final String value) {
        return VALUE_INDEX.require(value, "project issues list health status");
    }
}

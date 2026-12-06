package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesUpdateSeverity {
    UNKNOWN("unknown"),
    LOW("low"),
    MEDIUM("medium"),
    HIGH("high"),
    CRITICAL("critical");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesUpdateSeverity> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesUpdateSeverity.class, GitLabProjectIssuesUpdateSeverity::value);

    private final String value;

    GitLabProjectIssuesUpdateSeverity(final String value) {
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
    public static GitLabProjectIssuesUpdateSeverity of(final String value) {
        return VALUE_INDEX.require(value, "project issues update severity");
    }
}

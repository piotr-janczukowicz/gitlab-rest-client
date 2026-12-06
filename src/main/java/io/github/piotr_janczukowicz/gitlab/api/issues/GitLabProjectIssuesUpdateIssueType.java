package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesUpdateIssueType {
    ISSUE("issue"),
    INCIDENT("incident"),
    TEST_CASE("test_case"),
    REQUIREMENT("requirement"),
    TASK("task"),
    TICKET("ticket");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesUpdateIssueType> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesUpdateIssueType.class, GitLabProjectIssuesUpdateIssueType::value);

    private final String value;

    GitLabProjectIssuesUpdateIssueType(final String value) {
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
    public static GitLabProjectIssuesUpdateIssueType of(final String value) {
        return VALUE_INDEX.require(value, "project issues update issue type");
    }
}

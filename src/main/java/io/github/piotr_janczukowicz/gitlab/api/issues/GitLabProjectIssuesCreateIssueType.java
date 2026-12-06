package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectIssuesCreateIssueType {
    ISSUE("issue"),
    INCIDENT("incident"),
    TEST_CASE("test_case"),
    REQUIREMENT("requirement"),
    TASK("task"),
    TICKET("ticket");

    private static final EnumUtils.ValueIndex<GitLabProjectIssuesCreateIssueType> VALUE_INDEX =
            EnumUtils.index(GitLabProjectIssuesCreateIssueType.class, GitLabProjectIssuesCreateIssueType::value);

    private final String value;

    GitLabProjectIssuesCreateIssueType(final String value) {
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
    public static GitLabProjectIssuesCreateIssueType of(final String value) {
        return VALUE_INDEX.require(value, "project issues create issue type");
    }
}

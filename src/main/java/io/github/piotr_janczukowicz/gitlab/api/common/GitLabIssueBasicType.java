package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabIssueBasicType {
    ISSUE("ISSUE"),
    INCIDENT("INCIDENT"),
    TEST_CASE("TEST_CASE"),
    REQUIREMENT("REQUIREMENT"),
    TASK("TASK"),
    TICKET("TICKET"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabIssueBasicType> VALUE_INDEX =
            EnumUtils.index(GitLabIssueBasicType.class, GitLabIssueBasicType::value);

    private final String value;

    GitLabIssueBasicType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabIssueBasicType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

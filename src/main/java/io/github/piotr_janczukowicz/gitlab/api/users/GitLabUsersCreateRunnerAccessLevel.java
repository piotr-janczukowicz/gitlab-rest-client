package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUsersCreateRunnerAccessLevel {
    NOT_PROTECTED("not_protected"),
    REF_PROTECTED("ref_protected");

    private static final EnumUtils.ValueIndex<GitLabUsersCreateRunnerAccessLevel> VALUE_INDEX =
            EnumUtils.index(GitLabUsersCreateRunnerAccessLevel.class, GitLabUsersCreateRunnerAccessLevel::value);

    private final String value;

    GitLabUsersCreateRunnerAccessLevel(final String value) {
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
    public static GitLabUsersCreateRunnerAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "users create runner access level");
    }
}

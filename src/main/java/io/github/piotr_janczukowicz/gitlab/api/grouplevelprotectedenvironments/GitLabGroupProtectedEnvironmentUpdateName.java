package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupProtectedEnvironmentUpdateName {
    PRODUCTION("production"),
    STAGING("staging"),
    TESTING("testing"),
    DEVELOPMENT("development"),
    OTHER("other");

    private static final EnumUtils.ValueIndex<GitLabGroupProtectedEnvironmentUpdateName> VALUE_INDEX = EnumUtils.index(
            GitLabGroupProtectedEnvironmentUpdateName.class, GitLabGroupProtectedEnvironmentUpdateName::value);

    private final String value;

    GitLabGroupProtectedEnvironmentUpdateName(final String value) {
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
    public static GitLabGroupProtectedEnvironmentUpdateName of(final String value) {
        return VALUE_INDEX.require(value, "group protected environment update name");
    }
}

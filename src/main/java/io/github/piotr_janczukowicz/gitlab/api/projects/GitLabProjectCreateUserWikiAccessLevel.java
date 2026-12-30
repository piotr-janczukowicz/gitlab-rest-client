package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateUserWikiAccessLevel {
    DISABLED("disabled"),
    PRIVATE("private"),
    ENABLED("enabled");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateUserWikiAccessLevel> VALUE_INDEX = EnumUtils.index(
            GitLabProjectCreateUserWikiAccessLevel.class, GitLabProjectCreateUserWikiAccessLevel::value);

    private final String value;

    GitLabProjectCreateUserWikiAccessLevel(final String value) {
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
    public static GitLabProjectCreateUserWikiAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "project create user wiki access level");
    }
}

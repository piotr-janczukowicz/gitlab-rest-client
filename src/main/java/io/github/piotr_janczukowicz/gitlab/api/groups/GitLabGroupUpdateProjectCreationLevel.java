package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateProjectCreationLevel {
    NOONE("noone"),
    OWNER("owner"),
    MAINTAINER("maintainer"),
    DEVELOPER("developer"),
    ADMINISTRATOR("administrator");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateProjectCreationLevel> VALUE_INDEX =
            EnumUtils.index(GitLabGroupUpdateProjectCreationLevel.class, GitLabGroupUpdateProjectCreationLevel::value);

    private final String value;

    GitLabGroupUpdateProjectCreationLevel(final String value) {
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
    public static GitLabGroupUpdateProjectCreationLevel of(final String value) {
        return VALUE_INDEX.require(value, "group update project creation level");
    }
}

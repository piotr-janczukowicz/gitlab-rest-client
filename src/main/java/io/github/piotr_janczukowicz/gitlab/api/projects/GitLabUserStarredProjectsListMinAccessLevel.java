package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserStarredProjectsListMinAccessLevel {
    GUEST(10),
    PLANNER(15),
    REPORTER(20),
    SECURITY_MANAGER(25),
    DEVELOPER(30),
    MAINTAINER(40),
    OWNER(50);

    private static final EnumUtils.ValueIndex<GitLabUserStarredProjectsListMinAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabUserStarredProjectsListMinAccessLevel.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabUserStarredProjectsListMinAccessLevel(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabUserStarredProjectsListMinAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "user starred projects list min access level");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMemberRolesCreateBaseAccessLevel {
    MINIMAL_ACCESS(5),
    GUEST(10),
    PLANNER(15),
    REPORTER(20),
    SECURITY_MANAGER(25),
    DEVELOPER(30),
    MAINTAINER(40);

    private static final EnumUtils.ValueIndex<GitLabGroupMemberRolesCreateBaseAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupMemberRolesCreateBaseAccessLevel.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupMemberRolesCreateBaseAccessLevel(final int value) {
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
    public static GitLabGroupMemberRolesCreateBaseAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "group member roles create base access level");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListInvitedGroupsMinAccessLevel {
    GUEST(10),
    PLANNER(15),
    REPORTER(20),
    SECURITY_MANAGER(25),
    DEVELOPER(30),
    MAINTAINER(40),
    OWNER(50);

    private static final EnumUtils.ValueIndex<GitLabGroupListInvitedGroupsMinAccessLevel> VALUE_INDEX = EnumUtils.index(
            GitLabGroupListInvitedGroupsMinAccessLevel.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupListInvitedGroupsMinAccessLevel(final int value) {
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
    public static GitLabGroupListInvitedGroupsMinAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "group list invited groups min access level");
    }
}

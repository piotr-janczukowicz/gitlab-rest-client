package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUsersListMembershipsType {
    PROJECT("Project"),
    NAMESPACE("Namespace");

    private static final EnumUtils.ValueIndex<GitLabUsersListMembershipsType> VALUE_INDEX =
            EnumUtils.index(GitLabUsersListMembershipsType.class, GitLabUsersListMembershipsType::value);

    private final String value;

    GitLabUsersListMembershipsType(final String value) {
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
    public static GitLabUsersListMembershipsType of(final String value) {
        return VALUE_INDEX.require(value, "users list memberships type");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMembersState {
    AWAITING("awaiting"),
    ACTIVE("active");

    private static final EnumUtils.ValueIndex<GitLabGroupMembersState> VALUE_INDEX =
            EnumUtils.index(GitLabGroupMembersState.class, GitLabGroupMembersState::value);

    private final String value;

    GitLabGroupMembersState(final String value) {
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
    public static GitLabGroupMembersState of(final String value) {
        return VALUE_INDEX.require(value, "group members state");
    }
}

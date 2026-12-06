package io.github.piotr_janczukowicz.gitlab.api.members;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectMembersListAllState {
    AWAITING("awaiting"),
    ACTIVE("active");

    private static final EnumUtils.ValueIndex<GitLabProjectMembersListAllState> VALUE_INDEX =
            EnumUtils.index(GitLabProjectMembersListAllState.class, GitLabProjectMembersListAllState::value);

    private final String value;

    GitLabProjectMembersListAllState(final String value) {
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
    public static GitLabProjectMembersListAllState of(final String value) {
        return VALUE_INDEX.require(value, "project members list all state");
    }
}

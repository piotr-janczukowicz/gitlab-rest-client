package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectListInvitedGroupsRelation {
    DIRECT("direct"),
    INHERITED("inherited");

    private static final EnumUtils.ValueIndex<GitLabProjectListInvitedGroupsRelation> VALUE_INDEX = EnumUtils.index(
            GitLabProjectListInvitedGroupsRelation.class, GitLabProjectListInvitedGroupsRelation::value);

    private final String value;

    GitLabProjectListInvitedGroupsRelation(final String value) {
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
    public static GitLabProjectListInvitedGroupsRelation of(final String value) {
        return VALUE_INDEX.require(value, "project list invited groups relation");
    }
}

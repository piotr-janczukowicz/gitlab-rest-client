package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupMilestonesUpdateStateEvent {
    CLOSE("close"),
    ACTIVATE("activate");

    private static final EnumUtils.ValueIndex<GitLabGroupMilestonesUpdateStateEvent> VALUE_INDEX =
            EnumUtils.index(GitLabGroupMilestonesUpdateStateEvent.class, GitLabGroupMilestonesUpdateStateEvent::value);

    private final String value;

    GitLabGroupMilestonesUpdateStateEvent(final String value) {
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
    public static GitLabGroupMilestonesUpdateStateEvent of(final String value) {
        return VALUE_INDEX.require(value, "group milestones update state event");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.epics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupEpicsUpdateStateEvent {
    REOPEN("reopen"),
    CLOSE("close");

    private static final EnumUtils.ValueIndex<GitLabGroupEpicsUpdateStateEvent> VALUE_INDEX =
            EnumUtils.index(GitLabGroupEpicsUpdateStateEvent.class, GitLabGroupEpicsUpdateStateEvent::value);

    private final String value;

    GitLabGroupEpicsUpdateStateEvent(final String value) {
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
    public static GitLabGroupEpicsUpdateStateEvent of(final String value) {
        return VALUE_INDEX.require(value, "group epics update state event");
    }
}

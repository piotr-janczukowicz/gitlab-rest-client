package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsUpdateWorkItemStateEvent {
    CLOSE("close"),
    REOPEN("reopen");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsUpdateWorkItemStateEvent> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectWorkItemsUpdateWorkItemStateEvent.class,
                    GitLabProjectWorkItemsUpdateWorkItemStateEvent::value);

    private final String value;

    GitLabProjectWorkItemsUpdateWorkItemStateEvent(final String value) {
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
    public static GitLabProjectWorkItemsUpdateWorkItemStateEvent of(final String value) {
        return VALUE_INDEX.require(value, "project work items update work item state event");
    }
}

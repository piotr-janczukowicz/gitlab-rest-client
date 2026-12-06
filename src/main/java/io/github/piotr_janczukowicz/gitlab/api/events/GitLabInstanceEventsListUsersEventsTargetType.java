package io.github.piotr_janczukowicz.gitlab.api.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceEventsListUsersEventsTargetType {
    ISSUE("issue"),
    MILESTONE("milestone"),
    MERGE_REQUEST("merge_request"),
    NOTE("note"),
    PROJECT("project"),
    SNIPPET("snippet"),
    USER("user"),
    WIKI("wiki"),
    DESIGN("design");

    private static final EnumUtils.ValueIndex<GitLabInstanceEventsListUsersEventsTargetType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabInstanceEventsListUsersEventsTargetType.class,
                    GitLabInstanceEventsListUsersEventsTargetType::value);

    private final String value;

    GitLabInstanceEventsListUsersEventsTargetType(final String value) {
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
    public static GitLabInstanceEventsListUsersEventsTargetType of(final String value) {
        return VALUE_INDEX.require(value, "instance events list users events target type");
    }
}

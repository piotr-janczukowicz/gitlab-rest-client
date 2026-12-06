package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabBroadcastMessagesUpdateTargetAccessLevel {
    GUEST(10),
    PLANNER(15),
    REPORTER(20),
    DEVELOPER(30),
    MAINTAINER(40),
    OWNER(50);

    private static final EnumUtils.ValueIndex<GitLabBroadcastMessagesUpdateTargetAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabBroadcastMessagesUpdateTargetAccessLevel.class, constant -> String.valueOf(constant.value));

    private final int value;

    GitLabBroadcastMessagesUpdateTargetAccessLevel(final int value) {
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
    public static GitLabBroadcastMessagesUpdateTargetAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "broadcast messages update target access level");
    }
}

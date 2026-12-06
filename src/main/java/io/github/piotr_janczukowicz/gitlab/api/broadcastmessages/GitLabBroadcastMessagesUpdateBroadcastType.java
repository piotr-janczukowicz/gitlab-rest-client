package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabBroadcastMessagesUpdateBroadcastType {
    BANNER("banner"),
    NOTIFICATION("notification");

    private static final EnumUtils.ValueIndex<GitLabBroadcastMessagesUpdateBroadcastType> VALUE_INDEX = EnumUtils.index(
            GitLabBroadcastMessagesUpdateBroadcastType.class, GitLabBroadcastMessagesUpdateBroadcastType::value);

    private final String value;

    GitLabBroadcastMessagesUpdateBroadcastType(final String value) {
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
    public static GitLabBroadcastMessagesUpdateBroadcastType of(final String value) {
        return VALUE_INDEX.require(value, "broadcast messages update broadcast type");
    }
}

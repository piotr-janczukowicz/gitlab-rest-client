package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabBroadcastMessagesCreateBroadcastType {
    BANNER("banner"),
    NOTIFICATION("notification");

    private static final EnumUtils.ValueIndex<GitLabBroadcastMessagesCreateBroadcastType> VALUE_INDEX = EnumUtils.index(
            GitLabBroadcastMessagesCreateBroadcastType.class, GitLabBroadcastMessagesCreateBroadcastType::value);

    private final String value;

    GitLabBroadcastMessagesCreateBroadcastType(final String value) {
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
    public static GitLabBroadcastMessagesCreateBroadcastType of(final String value) {
        return VALUE_INDEX.require(value, "broadcast messages create broadcast type");
    }
}

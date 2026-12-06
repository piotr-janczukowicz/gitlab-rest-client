package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMobilePushSubscriptionContentKey {
    MISSING("missing"),
    PRESENT("present"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMobilePushSubscriptionContentKey> VALUE_INDEX = EnumUtils.index(
            GitLabMobilePushSubscriptionContentKey.class, GitLabMobilePushSubscriptionContentKey::value);

    private final String value;

    GitLabMobilePushSubscriptionContentKey(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabMobilePushSubscriptionContentKey of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

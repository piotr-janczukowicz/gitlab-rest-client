package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMobilePushSubscriptionsCreateKind {
    ALERT("alert"),
    WIDGETS("widgets");

    private static final EnumUtils.ValueIndex<GitLabMobilePushSubscriptionsCreateKind> VALUE_INDEX = EnumUtils.index(
            GitLabMobilePushSubscriptionsCreateKind.class, GitLabMobilePushSubscriptionsCreateKind::value);

    private final String value;

    GitLabMobilePushSubscriptionsCreateKind(final String value) {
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
    public static GitLabMobilePushSubscriptionsCreateKind of(final String value) {
        return VALUE_INDEX.require(value, "mobile push subscriptions create kind");
    }
}

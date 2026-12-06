package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMobilePushSubscriptionsCreateApnsEnvironment {
    PRODUCTION("production"),
    SANDBOX("sandbox");

    private static final EnumUtils.ValueIndex<GitLabMobilePushSubscriptionsCreateApnsEnvironment> VALUE_INDEX =
            EnumUtils.index(
                    GitLabMobilePushSubscriptionsCreateApnsEnvironment.class,
                    GitLabMobilePushSubscriptionsCreateApnsEnvironment::value);

    private final String value;

    GitLabMobilePushSubscriptionsCreateApnsEnvironment(final String value) {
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
    public static GitLabMobilePushSubscriptionsCreateApnsEnvironment of(final String value) {
        return VALUE_INDEX.require(value, "mobile push subscriptions create apns environment");
    }
}

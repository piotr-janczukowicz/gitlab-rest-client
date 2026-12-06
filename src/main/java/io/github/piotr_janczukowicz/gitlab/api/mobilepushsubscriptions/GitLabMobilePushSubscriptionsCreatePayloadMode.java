package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMobilePushSubscriptionsCreatePayloadMode {
    FULL("full"),
    ID_ONLY("id_only");

    private static final EnumUtils.ValueIndex<GitLabMobilePushSubscriptionsCreatePayloadMode> VALUE_INDEX =
            EnumUtils.index(
                    GitLabMobilePushSubscriptionsCreatePayloadMode.class,
                    GitLabMobilePushSubscriptionsCreatePayloadMode::value);

    private final String value;

    GitLabMobilePushSubscriptionsCreatePayloadMode(final String value) {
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
    public static GitLabMobilePushSubscriptionsCreatePayloadMode of(final String value) {
        return VALUE_INDEX.require(value, "mobile push subscriptions create payload mode");
    }
}

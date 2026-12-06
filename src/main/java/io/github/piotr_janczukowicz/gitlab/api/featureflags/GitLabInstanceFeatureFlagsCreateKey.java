package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceFeatureFlagsCreateKey {
    PERCENTAGE_OF_ACTORS("percentage_of_actors"),
    PERCENTAGE_OF_TIME("percentage_of_time");

    private static final EnumUtils.ValueIndex<GitLabInstanceFeatureFlagsCreateKey> VALUE_INDEX =
            EnumUtils.index(GitLabInstanceFeatureFlagsCreateKey.class, GitLabInstanceFeatureFlagsCreateKey::value);

    private final String value;

    GitLabInstanceFeatureFlagsCreateKey(final String value) {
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
    public static GitLabInstanceFeatureFlagsCreateKey of(final String value) {
        return VALUE_INDEX.require(value, "instance feature flags create key");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole {
    NO_ONE_ALLOWED("no_one_allowed"),
    DEVELOPER("developer"),
    MAINTAINER("maintainer"),
    OWNER("owner");

    private static final EnumUtils.ValueIndex<GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole.class,
                    GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole::value);

    private final String value;

    GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole(final String value) {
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
    public static GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole of(final String value) {
        return VALUE_INDEX.require(value, "project feature flags update feature flags setting minimum role");
    }
}

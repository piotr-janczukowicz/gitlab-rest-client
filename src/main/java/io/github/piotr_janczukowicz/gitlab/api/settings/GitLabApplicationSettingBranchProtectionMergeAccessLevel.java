package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;
import org.jspecify.annotations.Nullable;

public enum GitLabApplicationSettingBranchProtectionMergeAccessLevel {
    DEVELOPER(30),
    MAINTAINER(40),
    ADMINISTRATOR(60),
    NO_ACCESS(0),
    UNRECOGNIZED(null);

    private static final EnumUtils.ValueIndex<GitLabApplicationSettingBranchProtectionMergeAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabApplicationSettingBranchProtectionMergeAccessLevel.class,
                    constant -> String.valueOf(constant.value));

    @JsonValue
    private final @Nullable Integer value;

    GitLabApplicationSettingBranchProtectionMergeAccessLevel(final @Nullable Integer value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalStateException if this is {@link #UNRECOGNIZED}
     */
    public int value() {
        if (value == null) {
            throw new IllegalStateException("UNRECOGNIZED has no value");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabApplicationSettingBranchProtectionMergeAccessLevel of(final int value) {
        return VALUE_INDEX.of(String.valueOf(value), UNRECOGNIZED);
    }
}

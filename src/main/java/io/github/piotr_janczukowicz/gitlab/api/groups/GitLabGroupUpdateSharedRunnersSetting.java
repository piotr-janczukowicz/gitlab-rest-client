package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateSharedRunnersSetting {
    DISABLED_AND_UNOVERRIDABLE("disabled_and_unoverridable"),
    DISABLED_AND_OVERRIDABLE("disabled_and_overridable"),
    ENABLED("enabled");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateSharedRunnersSetting> VALUE_INDEX =
            EnumUtils.index(GitLabGroupUpdateSharedRunnersSetting.class, GitLabGroupUpdateSharedRunnersSetting::value);

    private final String value;

    GitLabGroupUpdateSharedRunnersSetting(final String value) {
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
    public static GitLabGroupUpdateSharedRunnersSetting of(final String value) {
        return VALUE_INDEX.require(value, "group update shared runners setting");
    }
}

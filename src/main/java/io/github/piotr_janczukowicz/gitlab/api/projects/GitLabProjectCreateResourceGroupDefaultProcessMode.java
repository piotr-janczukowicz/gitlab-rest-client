package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateResourceGroupDefaultProcessMode {
    UNORDERED("unordered"),
    OLDEST_FIRST("oldest_first"),
    NEWEST_FIRST("newest_first"),
    NEWEST_READY_FIRST("newest_ready_first");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateResourceGroupDefaultProcessMode> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCreateResourceGroupDefaultProcessMode.class,
                    GitLabProjectCreateResourceGroupDefaultProcessMode::value);

    private final String value;

    GitLabProjectCreateResourceGroupDefaultProcessMode(final String value) {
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
    public static GitLabProjectCreateResourceGroupDefaultProcessMode of(final String value) {
        return VALUE_INDEX.require(value, "project create resource group default process mode");
    }
}

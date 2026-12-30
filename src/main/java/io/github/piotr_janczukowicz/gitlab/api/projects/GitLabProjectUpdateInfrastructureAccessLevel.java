package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateInfrastructureAccessLevel {
    DISABLED("disabled"),
    PRIVATE("private"),
    ENABLED("enabled");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateInfrastructureAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateInfrastructureAccessLevel.class,
                    GitLabProjectUpdateInfrastructureAccessLevel::value);

    private final String value;

    GitLabProjectUpdateInfrastructureAccessLevel(final String value) {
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
    public static GitLabProjectUpdateInfrastructureAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "project update infrastructure access level");
    }
}

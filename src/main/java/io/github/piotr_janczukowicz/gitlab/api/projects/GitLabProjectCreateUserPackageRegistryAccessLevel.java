package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateUserPackageRegistryAccessLevel {
    DISABLED("disabled"),
    PRIVATE("private"),
    ENABLED("enabled"),
    PUBLIC("public");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateUserPackageRegistryAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCreateUserPackageRegistryAccessLevel.class,
                    GitLabProjectCreateUserPackageRegistryAccessLevel::value);

    private final String value;

    GitLabProjectCreateUserPackageRegistryAccessLevel(final String value) {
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
    public static GitLabProjectCreateUserPackageRegistryAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "project create user package registry access level");
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateUserSecurityAndComplianceAccessLevel {
    DISABLED("disabled"),
    PRIVATE("private"),
    ENABLED("enabled");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateUserSecurityAndComplianceAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCreateUserSecurityAndComplianceAccessLevel.class,
                    GitLabProjectCreateUserSecurityAndComplianceAccessLevel::value);

    private final String value;

    GitLabProjectCreateUserSecurityAndComplianceAccessLevel(final String value) {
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
    public static GitLabProjectCreateUserSecurityAndComplianceAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "project create user security and compliance access level");
    }
}

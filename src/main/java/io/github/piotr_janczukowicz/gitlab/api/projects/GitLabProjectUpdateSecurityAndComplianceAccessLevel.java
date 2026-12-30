package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateSecurityAndComplianceAccessLevel {
    DISABLED("disabled"),
    PRIVATE("private"),
    ENABLED("enabled");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateSecurityAndComplianceAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateSecurityAndComplianceAccessLevel.class,
                    GitLabProjectUpdateSecurityAndComplianceAccessLevel::value);

    private final String value;

    GitLabProjectUpdateSecurityAndComplianceAccessLevel(final String value) {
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
    public static GitLabProjectUpdateSecurityAndComplianceAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "project update security and compliance access level");
    }
}

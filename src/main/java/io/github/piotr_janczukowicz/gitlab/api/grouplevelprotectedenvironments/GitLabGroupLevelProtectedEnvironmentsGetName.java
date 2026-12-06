package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupLevelProtectedEnvironmentsGetName {
    PRODUCTION("production"),
    STAGING("staging"),
    TESTING("testing"),
    DEVELOPMENT("development"),
    OTHER("other");

    private static final EnumUtils.ValueIndex<GitLabGroupLevelProtectedEnvironmentsGetName> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupLevelProtectedEnvironmentsGetName.class,
                    GitLabGroupLevelProtectedEnvironmentsGetName::value);

    private final String value;

    GitLabGroupLevelProtectedEnvironmentsGetName(final String value) {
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
    public static GitLabGroupLevelProtectedEnvironmentsGetName of(final String value) {
        return VALUE_INDEX.require(value, "group level protected environments get name");
    }
}

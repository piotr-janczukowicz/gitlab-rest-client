package io.github.piotr_janczukowicz.gitlab.api.keys;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabKeysCreateUsersKeyUsageType {
    AUTH_AND_SIGNING("auth_and_signing"),
    AUTH("auth"),
    SIGNING("signing");

    private static final EnumUtils.ValueIndex<GitLabKeysCreateUsersKeyUsageType> VALUE_INDEX =
            EnumUtils.index(GitLabKeysCreateUsersKeyUsageType.class, GitLabKeysCreateUsersKeyUsageType::value);

    private final String value;

    GitLabKeysCreateUsersKeyUsageType(final String value) {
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
    public static GitLabKeysCreateUsersKeyUsageType of(final String value) {
        return VALUE_INDEX.require(value, "keys create users key usage type");
    }
}

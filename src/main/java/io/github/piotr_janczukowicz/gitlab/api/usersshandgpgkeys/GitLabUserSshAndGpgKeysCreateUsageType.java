package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserSshAndGpgKeysCreateUsageType {
    AUTH_AND_SIGNING("auth_and_signing"),
    AUTH("auth"),
    SIGNING("signing");

    private static final EnumUtils.ValueIndex<GitLabUserSshAndGpgKeysCreateUsageType> VALUE_INDEX = EnumUtils.index(
            GitLabUserSshAndGpgKeysCreateUsageType.class, GitLabUserSshAndGpgKeysCreateUsageType::value);

    private final String value;

    GitLabUserSshAndGpgKeysCreateUsageType(final String value) {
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
    public static GitLabUserSshAndGpgKeysCreateUsageType of(final String value) {
        return VALUE_INDEX.require(value, "user ssh and gpg keys create usage type");
    }
}

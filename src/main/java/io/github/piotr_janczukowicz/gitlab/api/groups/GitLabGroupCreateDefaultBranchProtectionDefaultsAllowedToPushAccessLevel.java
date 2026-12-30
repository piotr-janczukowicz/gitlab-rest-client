package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel {
    DEVELOPER(30),
    MAINTAINER(40),
    ADMINISTRATOR(60),
    NO_ACCESS(0);

    private static final EnumUtils.ValueIndex<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel(final int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "group create default branch protection defaults allowed to push access level");
    }
}

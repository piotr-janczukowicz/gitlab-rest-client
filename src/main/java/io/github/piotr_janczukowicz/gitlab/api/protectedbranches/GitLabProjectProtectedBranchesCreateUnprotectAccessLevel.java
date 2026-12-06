package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedBranchesCreateUnprotectAccessLevel {
    DEVELOPER(30),
    MAINTAINER(40),
    ADMINISTRATOR(60);

    private static final EnumUtils.ValueIndex<GitLabProjectProtectedBranchesCreateUnprotectAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectProtectedBranchesCreateUnprotectAccessLevel.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabProjectProtectedBranchesCreateUnprotectAccessLevel(final int value) {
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
    public static GitLabProjectProtectedBranchesCreateUnprotectAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "project protected branches create unprotect access level");
    }
}

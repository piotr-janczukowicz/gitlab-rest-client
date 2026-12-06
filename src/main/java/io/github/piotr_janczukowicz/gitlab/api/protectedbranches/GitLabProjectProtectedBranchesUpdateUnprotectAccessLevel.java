package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel {
    DEVELOPER(30),
    MAINTAINER(40),
    ADMINISTRATOR(60);

    private static final EnumUtils.ValueIndex<GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel(final int value) {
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
    public static GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel of(final int value) {
        return VALUE_INDEX.require(String.valueOf(value), "project protected branches update unprotect access level");
    }
}

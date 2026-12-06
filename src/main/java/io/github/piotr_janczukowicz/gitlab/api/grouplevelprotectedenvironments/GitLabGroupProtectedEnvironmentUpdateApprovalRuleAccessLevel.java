package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel {
    MAINTAINER(40),
    DEVELOPER(30),
    REPORTER(20),
    ADMINISTRATOR(60);

    private static final EnumUtils.ValueIndex<GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel(final int value) {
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
    public static GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "group protected environment update approval rule access level");
    }
}

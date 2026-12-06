package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType {
    N_0(0),
    N_1(1);

    private static final EnumUtils.ValueIndex<GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType.class,
                    constant -> String.valueOf(constant.value));

    private final int value;

    GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType(final int value) {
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
    public static GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType of(final int value) {
        return VALUE_INDEX.require(
                String.valueOf(value), "project protected environment update approval rule group inheritance type");
    }
}

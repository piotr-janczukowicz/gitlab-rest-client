package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectTerraformStateRuleUpdateAllowedFrom {
    ANYWHERE("anywhere"),
    CI_ONLY("ci_only"),
    CI_ON_PROTECTED_BRANCH_ONLY("ci_on_protected_branch_only");

    private static final EnumUtils.ValueIndex<GitLabProjectTerraformStateRuleUpdateAllowedFrom> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectTerraformStateRuleUpdateAllowedFrom.class,
                    GitLabProjectTerraformStateRuleUpdateAllowedFrom::value);

    private final String value;

    GitLabProjectTerraformStateRuleUpdateAllowedFrom(final String value) {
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
    public static GitLabProjectTerraformStateRuleUpdateAllowedFrom of(final String value) {
        return VALUE_INDEX.require(value, "project terraform state rule update allowed from");
    }
}

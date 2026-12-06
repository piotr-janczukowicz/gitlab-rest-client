package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite {
    DEVELOPER("developer"),
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite.class,
                    GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite::value);

    private final String value;

    GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite(final String value) {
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
    public static GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite of(final String value) {
        return VALUE_INDEX.require(value, "project terraform state rule update minimum access level for write");
    }
}

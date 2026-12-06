package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectTerraformModulesCallByModuleVersionTerraformGet {
    N_1("1");

    private static final EnumUtils.ValueIndex<GitLabProjectTerraformModulesCallByModuleVersionTerraformGet>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectTerraformModulesCallByModuleVersionTerraformGet.class,
                    GitLabProjectTerraformModulesCallByModuleVersionTerraformGet::value);

    private final String value;

    GitLabProjectTerraformModulesCallByModuleVersionTerraformGet(final String value) {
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
    public static GitLabProjectTerraformModulesCallByModuleVersionTerraformGet of(final String value) {
        return VALUE_INDEX.require(value, "project terraform modules call by module version terraform get");
    }
}

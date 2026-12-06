package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformModulesCallByModuleVersionTerraformGetTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformModulesCallByModuleVersionTerraformGet> {

    GitLabProjectTerraformModulesCallByModuleVersionTerraformGetTest() {
        super(
                GitLabProjectTerraformModulesCallByModuleVersionTerraformGet.class,
                GitLabProjectTerraformModulesCallByModuleVersionTerraformGet::of,
                GitLabProjectTerraformModulesCallByModuleVersionTerraformGet::value,
                "unknown-value");
    }
}

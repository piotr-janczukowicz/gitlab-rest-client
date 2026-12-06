package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformModulesCallTerraformGetTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformModulesCallTerraformGet> {

    GitLabProjectTerraformModulesCallTerraformGetTest() {
        super(
                GitLabProjectTerraformModulesCallTerraformGet.class,
                GitLabProjectTerraformModulesCallTerraformGet::of,
                GitLabProjectTerraformModulesCallTerraformGet::value,
                "unknown-value");
    }
}

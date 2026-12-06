package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformStateRuleUpdateAllowedFromTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformStateRuleUpdateAllowedFrom> {

    GitLabProjectTerraformStateRuleUpdateAllowedFromTest() {
        super(
                GitLabProjectTerraformStateRuleUpdateAllowedFrom.class,
                GitLabProjectTerraformStateRuleUpdateAllowedFrom::of,
                GitLabProjectTerraformStateRuleUpdateAllowedFrom::value,
                "unknown-value");
    }
}

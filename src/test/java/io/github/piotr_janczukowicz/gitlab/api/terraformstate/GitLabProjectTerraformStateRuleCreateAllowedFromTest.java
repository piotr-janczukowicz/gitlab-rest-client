package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformStateRuleCreateAllowedFromTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformStateRuleCreateAllowedFrom> {

    GitLabProjectTerraformStateRuleCreateAllowedFromTest() {
        super(
                GitLabProjectTerraformStateRuleCreateAllowedFrom.class,
                GitLabProjectTerraformStateRuleCreateAllowedFrom::of,
                GitLabProjectTerraformStateRuleCreateAllowedFrom::value,
                "unknown-value");
    }
}

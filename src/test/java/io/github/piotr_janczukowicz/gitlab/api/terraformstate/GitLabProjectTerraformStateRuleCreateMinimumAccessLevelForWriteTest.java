package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWriteTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite> {

    GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWriteTest() {
        super(
                GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite.class,
                GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite::of,
                GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite::value,
                "unknown-value");
    }
}

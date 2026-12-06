package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWriteTest
        extends AbstractClosedStringEnumTest<GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite> {

    GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWriteTest() {
        super(
                GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite.class,
                GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite::of,
                GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite::value,
                "unknown-value");
    }
}

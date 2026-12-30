package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRoleTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole> {

    GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRoleTest() {
        super(
                GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole.class,
                GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole::of,
                GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole::value,
                "unknown-value");
    }
}

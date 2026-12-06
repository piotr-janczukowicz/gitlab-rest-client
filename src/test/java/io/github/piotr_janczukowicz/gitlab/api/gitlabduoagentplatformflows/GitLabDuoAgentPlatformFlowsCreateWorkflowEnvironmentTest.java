package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironmentTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment> {

    GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironmentTest() {
        super(
                GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment.class,
                GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment::of,
                GitLabDuoAgentPlatformFlowsCreateWorkflowEnvironment::value,
                "unknown-value");
    }
}

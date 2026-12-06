package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowSourceTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsCreateWorkflowSource> {

    GitLabDuoAgentPlatformFlowsCreateWorkflowSourceTest() {
        super(
                GitLabDuoAgentPlatformFlowsCreateWorkflowSource.class,
                GitLabDuoAgentPlatformFlowsCreateWorkflowSource::of,
                GitLabDuoAgentPlatformFlowsCreateWorkflowSource::value,
                "unknown-value");
    }
}

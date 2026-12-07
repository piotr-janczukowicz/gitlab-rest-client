package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchemaTest
        extends AbstractClosedEnumTest<GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema, Integer> {

    GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchemaTest() {
        super(
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema.class,
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema::of,
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema::value,
                -12_345);
    }
}

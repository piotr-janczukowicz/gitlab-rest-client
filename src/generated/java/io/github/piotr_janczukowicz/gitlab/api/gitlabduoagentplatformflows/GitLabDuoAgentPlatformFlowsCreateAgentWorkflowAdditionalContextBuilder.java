package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder {

    private String category;
    private String content;

    private GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder builder(final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext from) {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder()
                .category(from.category())
                .content(from.content());
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContextBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext build() {
        return new GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext(category, content);
    }
}

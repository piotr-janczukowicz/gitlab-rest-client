package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder {

    private String category;
    private String content;

    private GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder builder(final GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext from) {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder()
                .category(from.category())
                .content(from.content());
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext build() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext(category, content);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder {

    private List<Map<String, Object>> allPrivileges;

    private GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder() {}

    public static GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder builder() {
        return new GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder();
    }

    public static GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder builder(final GitLabAiDuoWorkflowsWorkflowAgentPrivileges from) {
        return new GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder()
                .allPrivileges(from.allPrivileges());
    }

    public GitLabAiDuoWorkflowsWorkflowAgentPrivilegesBuilder allPrivileges(final List<Map<String, Object>> allPrivileges) {
        this.allPrivileges = allPrivileges;
        return this;
    }

    public GitLabAiDuoWorkflowsWorkflowAgentPrivileges build() {
        return new GitLabAiDuoWorkflowsWorkflowAgentPrivileges(allPrivileges);
    }
}

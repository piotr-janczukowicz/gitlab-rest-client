package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectListAiAgentSessionsFilterBuilder {

    private GitLabProjectListAiAgentSessionsAgentType agentType;
    private GitLabProjectListAiAgentSessionsStatus status;
    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabProjectListAiAgentSessionsFilterBuilder() {}

    public static GitLabProjectListAiAgentSessionsFilterBuilder builder() {
        return new GitLabProjectListAiAgentSessionsFilterBuilder();
    }

    public static GitLabProjectListAiAgentSessionsFilterBuilder builder(final GitLabProjectListAiAgentSessionsFilter from) {
        return new GitLabProjectListAiAgentSessionsFilterBuilder()
                .agentType(from.agentType())
                .status(from.status())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabProjectListAiAgentSessionsFilterBuilder agentType(final GitLabProjectListAiAgentSessionsAgentType agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabProjectListAiAgentSessionsFilterBuilder status(final GitLabProjectListAiAgentSessionsStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectListAiAgentSessionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectListAiAgentSessionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectListAiAgentSessionsFilter build() {
        return new GitLabProjectListAiAgentSessionsFilter(agentType, status, createdAfter, createdBefore);
    }
}

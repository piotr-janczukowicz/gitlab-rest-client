package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder {

    private Boolean full;
    private String thread;

    private GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder builder(final GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter from) {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder()
                .full(from.full())
                .thread(from.thread());
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder full(final Boolean full) {
        this.full = full;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder thread(final String thread) {
        this.thread = thread;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter build() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter(full, thread);
    }
}

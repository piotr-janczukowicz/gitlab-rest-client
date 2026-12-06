package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder {

    private String id;
    private String type;
    private String source;
    private Instant time;
    private Map<String, Object> data;

    private GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder builder(final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent from) {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder()
                .id(from.id())
                .type(from.type())
                .source(from.source())
                .time(from.time())
                .data(from.data());
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder time(final Instant time) {
        this.time = time;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventBuilder data(final Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent build() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent(id, type, source, time, data);
    }
}

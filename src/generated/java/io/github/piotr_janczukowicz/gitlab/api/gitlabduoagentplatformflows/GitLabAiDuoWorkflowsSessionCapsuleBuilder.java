package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAiDuoWorkflowsSessionCapsuleBuilder {

    private Long id;
    private Long workflowId;
    private String threadTs;
    private Long size;
    private Instant createdAt;
    private Instant expireAt;
    private String downloadUrl;

    private GitLabAiDuoWorkflowsSessionCapsuleBuilder() {}

    public static GitLabAiDuoWorkflowsSessionCapsuleBuilder builder() {
        return new GitLabAiDuoWorkflowsSessionCapsuleBuilder();
    }

    public static GitLabAiDuoWorkflowsSessionCapsuleBuilder builder(final GitLabAiDuoWorkflowsSessionCapsule from) {
        return new GitLabAiDuoWorkflowsSessionCapsuleBuilder()
                .id(from.id())
                .workflowId(from.workflowId())
                .threadTs(from.threadTs())
                .size(from.size())
                .createdAt(from.createdAt())
                .expireAt(from.expireAt())
                .downloadUrl(from.downloadUrl());
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder workflowId(final Long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder expireAt(final Instant expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsuleBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitLabAiDuoWorkflowsSessionCapsule build() {
        return new GitLabAiDuoWorkflowsSessionCapsule(id, workflowId, threadTs, size, createdAt, expireAt, downloadUrl);
    }
}

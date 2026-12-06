package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAiExternalAgentsSessionBuilder {

    private Long id;
    private String agentType;
    private Long userId;
    private String status;
    private String flowType;
    private String glabVersion;
    private String agentVersion;
    private String syncType;
    private String externalXid;
    private String parentExternalXid;
    private Instant sessionStartedAt;
    private Instant sessionFinishedAt;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabAiExternalAgentsSessionBuilder() {}

    public static GitLabAiExternalAgentsSessionBuilder builder() {
        return new GitLabAiExternalAgentsSessionBuilder();
    }

    public static GitLabAiExternalAgentsSessionBuilder builder(final GitLabAiExternalAgentsSession from) {
        return new GitLabAiExternalAgentsSessionBuilder()
                .id(from.id())
                .agentType(from.agentType())
                .userId(from.userId())
                .status(from.status())
                .flowType(from.flowType())
                .glabVersion(from.glabVersion())
                .agentVersion(from.agentVersion())
                .syncType(from.syncType())
                .externalXid(from.externalXid())
                .parentExternalXid(from.parentExternalXid())
                .sessionStartedAt(from.sessionStartedAt())
                .sessionFinishedAt(from.sessionFinishedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabAiExternalAgentsSessionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder agentType(final String agentType) {
        this.agentType = agentType;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder flowType(final String flowType) {
        this.flowType = flowType;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder glabVersion(final String glabVersion) {
        this.glabVersion = glabVersion;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder agentVersion(final String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder syncType(final String syncType) {
        this.syncType = syncType;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder externalXid(final String externalXid) {
        this.externalXid = externalXid;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder parentExternalXid(final String parentExternalXid) {
        this.parentExternalXid = parentExternalXid;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder sessionStartedAt(final Instant sessionStartedAt) {
        this.sessionStartedAt = sessionStartedAt;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder sessionFinishedAt(final Instant sessionFinishedAt) {
        this.sessionFinishedAt = sessionFinishedAt;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiExternalAgentsSessionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAiExternalAgentsSession build() {
        return new GitLabAiExternalAgentsSession(id, agentType, userId, status, flowType, glabVersion, agentVersion, syncType, externalXid, parentExternalXid, sessionStartedAt, sessionFinishedAt, createdAt, updatedAt);
    }
}

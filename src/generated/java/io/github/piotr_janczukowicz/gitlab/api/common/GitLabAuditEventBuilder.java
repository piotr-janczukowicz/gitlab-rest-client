package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabAuditEventBuilder {

    private Long id;
    private Long authorId;
    private Long entityId;
    private String entityType;
    private String eventName;
    private Map<String, Object> details;
    private Instant createdAt;

    private GitLabAuditEventBuilder() {}

    public static GitLabAuditEventBuilder builder() {
        return new GitLabAuditEventBuilder();
    }

    public static GitLabAuditEventBuilder builder(final GitLabAuditEvent from) {
        return new GitLabAuditEventBuilder()
                .id(from.id())
                .authorId(from.authorId())
                .entityId(from.entityId())
                .entityType(from.entityType())
                .eventName(from.eventName())
                .details(from.details())
                .createdAt(from.createdAt());
    }

    public GitLabAuditEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAuditEventBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabAuditEventBuilder entityId(final Long entityId) {
        this.entityId = entityId;
        return this;
    }

    public GitLabAuditEventBuilder entityType(final String entityType) {
        this.entityType = entityType;
        return this;
    }

    public GitLabAuditEventBuilder eventName(final String eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabAuditEventBuilder details(final Map<String, Object> details) {
        this.details = details;
        return this;
    }

    public GitLabAuditEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAuditEvent build() {
        return new GitLabAuditEvent(id, authorId, entityId, entityType, eventName, details, createdAt);
    }
}

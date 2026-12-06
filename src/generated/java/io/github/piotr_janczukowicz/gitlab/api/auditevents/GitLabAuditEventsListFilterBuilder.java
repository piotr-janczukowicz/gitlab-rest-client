package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAuditEventsListFilterBuilder {

    private GitLabAuditEventsListEntityType entityType;
    private Long entityId;
    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabAuditEventsListFilterBuilder() {}

    public static GitLabAuditEventsListFilterBuilder builder() {
        return new GitLabAuditEventsListFilterBuilder();
    }

    public static GitLabAuditEventsListFilterBuilder builder(final GitLabAuditEventsListFilter from) {
        return new GitLabAuditEventsListFilterBuilder()
                .entityType(from.entityType())
                .entityId(from.entityId())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabAuditEventsListFilterBuilder entityType(final GitLabAuditEventsListEntityType entityType) {
        this.entityType = entityType;
        return this;
    }

    public GitLabAuditEventsListFilterBuilder entityId(final Long entityId) {
        this.entityId = entityId;
        return this;
    }

    public GitLabAuditEventsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabAuditEventsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabAuditEventsListFilter build() {
        return new GitLabAuditEventsListFilter(entityType, entityId, createdAfter, createdBefore);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import java.time.Instant;

public final class AuditEventsCatalogFixtures {

    private AuditEventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAuditEventsListFilter auditEventsListFilter() {
        return GitLabAuditEventsListFilterBuilder.builder()
                .entityType(GitLabAuditEventsListEntityType.PROJECT)
                .entityId(3_000_000_000L)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}

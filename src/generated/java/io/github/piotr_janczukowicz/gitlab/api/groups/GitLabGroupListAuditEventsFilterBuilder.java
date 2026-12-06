package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupListAuditEventsFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabGroupListAuditEventsFilterBuilder() {}

    public static GitLabGroupListAuditEventsFilterBuilder builder() {
        return new GitLabGroupListAuditEventsFilterBuilder();
    }

    public static GitLabGroupListAuditEventsFilterBuilder builder(final GitLabGroupListAuditEventsFilter from) {
        return new GitLabGroupListAuditEventsFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabGroupListAuditEventsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListAuditEventsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListAuditEventsFilter build() {
        return new GitLabGroupListAuditEventsFilter(createdAfter, createdBefore);
    }
}

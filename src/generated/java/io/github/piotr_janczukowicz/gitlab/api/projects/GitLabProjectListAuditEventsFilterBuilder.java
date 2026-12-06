package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectListAuditEventsFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabProjectListAuditEventsFilterBuilder() {}

    public static GitLabProjectListAuditEventsFilterBuilder builder() {
        return new GitLabProjectListAuditEventsFilterBuilder();
    }

    public static GitLabProjectListAuditEventsFilterBuilder builder(final GitLabProjectListAuditEventsFilter from) {
        return new GitLabProjectListAuditEventsFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabProjectListAuditEventsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectListAuditEventsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectListAuditEventsFilter build() {
        return new GitLabProjectListAuditEventsFilter(createdAfter, createdBefore);
    }
}

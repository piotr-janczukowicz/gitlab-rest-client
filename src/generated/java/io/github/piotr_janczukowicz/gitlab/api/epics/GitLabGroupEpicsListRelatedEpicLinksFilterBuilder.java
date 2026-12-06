package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupEpicsListRelatedEpicLinksFilterBuilder {

    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant createdBefore;
    private Instant createdAfter;

    private GitLabGroupEpicsListRelatedEpicLinksFilterBuilder() {}

    public static GitLabGroupEpicsListRelatedEpicLinksFilterBuilder builder() {
        return new GitLabGroupEpicsListRelatedEpicLinksFilterBuilder();
    }

    public static GitLabGroupEpicsListRelatedEpicLinksFilterBuilder builder(final GitLabGroupEpicsListRelatedEpicLinksFilter from) {
        return new GitLabGroupEpicsListRelatedEpicLinksFilterBuilder()
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter());
    }

    public GitLabGroupEpicsListRelatedEpicLinksFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupEpicsListRelatedEpicLinksFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupEpicsListRelatedEpicLinksFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEpicsListRelatedEpicLinksFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEpicsListRelatedEpicLinksFilter build() {
        return new GitLabGroupEpicsListRelatedEpicLinksFilter(updatedBefore, updatedAfter, createdBefore, createdAfter);
    }
}

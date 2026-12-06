package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabRelationImportTrackerBuilder {

    private Long id;
    private String projectPath;
    private String relation;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabRelationImportTrackerBuilder() {}

    public static GitLabRelationImportTrackerBuilder builder() {
        return new GitLabRelationImportTrackerBuilder();
    }

    public static GitLabRelationImportTrackerBuilder builder(final GitLabRelationImportTracker from) {
        return new GitLabRelationImportTrackerBuilder()
                .id(from.id())
                .projectPath(from.projectPath())
                .relation(from.relation())
                .status(from.status())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabRelationImportTrackerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabRelationImportTrackerBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabRelationImportTrackerBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabRelationImportTrackerBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabRelationImportTrackerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabRelationImportTrackerBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabRelationImportTracker build() {
        return new GitLabRelationImportTracker(id, projectPath, relation, status, createdAt, updatedAt);
    }
}

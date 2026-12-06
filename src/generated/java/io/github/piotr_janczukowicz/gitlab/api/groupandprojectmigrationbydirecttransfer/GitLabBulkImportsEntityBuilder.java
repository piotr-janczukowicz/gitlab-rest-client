package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabBulkImportsEntityBuilder {

    private Long id;
    private Long bulkImportId;
    private GitLabBulkImportsEntityStatus status;
    private GitLabBulkImportsEntityType entityType;
    private String sourceFullPath;
    private String destinationFullPath;
    private String destinationName;
    private String destinationSlug;
    private String destinationNamespace;
    private Long parentId;
    private Long namespaceId;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private List<GitLabBulkImportsEntityFailure> failures;
    private Boolean migrateProjects;
    private Boolean migrateMemberships;
    private Boolean hasFailures;
    private Map<String, Object> stats;

    private GitLabBulkImportsEntityBuilder() {}

    public static GitLabBulkImportsEntityBuilder builder() {
        return new GitLabBulkImportsEntityBuilder();
    }

    public static GitLabBulkImportsEntityBuilder builder(final GitLabBulkImportsEntity from) {
        return new GitLabBulkImportsEntityBuilder()
                .id(from.id())
                .bulkImportId(from.bulkImportId())
                .status(from.status())
                .entityType(from.entityType())
                .sourceFullPath(from.sourceFullPath())
                .destinationFullPath(from.destinationFullPath())
                .destinationName(from.destinationName())
                .destinationSlug(from.destinationSlug())
                .destinationNamespace(from.destinationNamespace())
                .parentId(from.parentId())
                .namespaceId(from.namespaceId())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .failures(from.failures())
                .migrateProjects(from.migrateProjects())
                .migrateMemberships(from.migrateMemberships())
                .hasFailures(from.hasFailures())
                .stats(from.stats());
    }

    public GitLabBulkImportsEntityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBulkImportsEntityBuilder bulkImportId(final Long bulkImportId) {
        this.bulkImportId = bulkImportId;
        return this;
    }

    public GitLabBulkImportsEntityBuilder status(final GitLabBulkImportsEntityStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBulkImportsEntityBuilder entityType(final GitLabBulkImportsEntityType entityType) {
        this.entityType = entityType;
        return this;
    }

    public GitLabBulkImportsEntityBuilder sourceFullPath(final String sourceFullPath) {
        this.sourceFullPath = sourceFullPath;
        return this;
    }

    public GitLabBulkImportsEntityBuilder destinationFullPath(final String destinationFullPath) {
        this.destinationFullPath = destinationFullPath;
        return this;
    }

    public GitLabBulkImportsEntityBuilder destinationName(final String destinationName) {
        this.destinationName = destinationName;
        return this;
    }

    public GitLabBulkImportsEntityBuilder destinationSlug(final String destinationSlug) {
        this.destinationSlug = destinationSlug;
        return this;
    }

    public GitLabBulkImportsEntityBuilder destinationNamespace(final String destinationNamespace) {
        this.destinationNamespace = destinationNamespace;
        return this;
    }

    public GitLabBulkImportsEntityBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabBulkImportsEntityBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabBulkImportsEntityBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabBulkImportsEntityBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBulkImportsEntityBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabBulkImportsEntityBuilder failures(final List<GitLabBulkImportsEntityFailure> failures) {
        this.failures = failures;
        return this;
    }

    public GitLabBulkImportsEntityBuilder migrateProjects(final Boolean migrateProjects) {
        this.migrateProjects = migrateProjects;
        return this;
    }

    public GitLabBulkImportsEntityBuilder migrateMemberships(final Boolean migrateMemberships) {
        this.migrateMemberships = migrateMemberships;
        return this;
    }

    public GitLabBulkImportsEntityBuilder hasFailures(final Boolean hasFailures) {
        this.hasFailures = hasFailures;
        return this;
    }

    public GitLabBulkImportsEntityBuilder stats(final Map<String, Object> stats) {
        this.stats = stats;
        return this;
    }

    public GitLabBulkImportsEntity build() {
        return new GitLabBulkImportsEntity(id, bulkImportId, status, entityType, sourceFullPath, destinationFullPath, destinationName, destinationSlug, destinationNamespace, parentId, namespaceId, projectId, createdAt, updatedAt, failures, migrateProjects, migrateMemberships, hasFailures, stats);
    }
}

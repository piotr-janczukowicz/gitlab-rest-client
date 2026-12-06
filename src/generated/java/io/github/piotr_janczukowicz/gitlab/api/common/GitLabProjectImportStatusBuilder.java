package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectImportStatusBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private String importStatus;
    private String importType;
    private String correlationId;
    private List<GitLabProjectImportFailedRelation> failedRelations;
    private String importError;
    private Map<String, Object> stats;

    private GitLabProjectImportStatusBuilder() {}

    public static GitLabProjectImportStatusBuilder builder() {
        return new GitLabProjectImportStatusBuilder();
    }

    public static GitLabProjectImportStatusBuilder builder(final GitLabProjectImportStatus from) {
        return new GitLabProjectImportStatusBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .importStatus(from.importStatus())
                .importType(from.importType())
                .correlationId(from.correlationId())
                .failedRelations(from.failedRelations())
                .importError(from.importError())
                .stats(from.stats());
    }

    public GitLabProjectImportStatusBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectImportStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectImportStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectImportStatusBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectImportStatusBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectImportStatusBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectImportStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectImportStatusBuilder importStatus(final String importStatus) {
        this.importStatus = importStatus;
        return this;
    }

    public GitLabProjectImportStatusBuilder importType(final String importType) {
        this.importType = importType;
        return this;
    }

    public GitLabProjectImportStatusBuilder correlationId(final String correlationId) {
        this.correlationId = correlationId;
        return this;
    }

    public GitLabProjectImportStatusBuilder failedRelations(final List<GitLabProjectImportFailedRelation> failedRelations) {
        this.failedRelations = failedRelations;
        return this;
    }

    public GitLabProjectImportStatusBuilder importError(final String importError) {
        this.importError = importError;
        return this;
    }

    public GitLabProjectImportStatusBuilder stats(final Map<String, Object> stats) {
        this.stats = stats;
        return this;
    }

    public GitLabProjectImportStatus build() {
        return new GitLabProjectImportStatus(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, importStatus, importType, correlationId, failedRelations, importError, stats);
    }
}

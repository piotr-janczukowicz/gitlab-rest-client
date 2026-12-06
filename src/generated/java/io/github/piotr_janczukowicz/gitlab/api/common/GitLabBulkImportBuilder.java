package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBulkImportBuilder {

    private Long id;
    private GitLabBulkImportStatus status;
    private String sourceType;
    private String sourceUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean hasFailures;

    private GitLabBulkImportBuilder() {}

    public static GitLabBulkImportBuilder builder() {
        return new GitLabBulkImportBuilder();
    }

    public static GitLabBulkImportBuilder builder(final GitLabBulkImport from) {
        return new GitLabBulkImportBuilder()
                .id(from.id())
                .status(from.status())
                .sourceType(from.sourceType())
                .sourceUrl(from.sourceUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .hasFailures(from.hasFailures());
    }

    public GitLabBulkImportBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBulkImportBuilder status(final GitLabBulkImportStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBulkImportBuilder sourceType(final String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabBulkImportBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitLabBulkImportBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBulkImportBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabBulkImportBuilder hasFailures(final Boolean hasFailures) {
        this.hasFailures = hasFailures;
        return this;
    }

    public GitLabBulkImport build() {
        return new GitLabBulkImport(id, status, sourceType, sourceUrl, createdAt, updatedAt, hasFailures);
    }
}

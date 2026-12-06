package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBatchedBackgroundMigrationBuilder {

    private String id;
    private String jobClassName;
    private String tableName;
    private String columnName;
    private GitLabBatchedBackgroundMigrationStatus status;
    private Double progress;
    private Instant createdAt;
    private String estimatedTimeRemaining;

    private GitLabBatchedBackgroundMigrationBuilder() {}

    public static GitLabBatchedBackgroundMigrationBuilder builder() {
        return new GitLabBatchedBackgroundMigrationBuilder();
    }

    public static GitLabBatchedBackgroundMigrationBuilder builder(final GitLabBatchedBackgroundMigration from) {
        return new GitLabBatchedBackgroundMigrationBuilder()
                .id(from.id())
                .jobClassName(from.jobClassName())
                .tableName(from.tableName())
                .columnName(from.columnName())
                .status(from.status())
                .progress(from.progress())
                .createdAt(from.createdAt())
                .estimatedTimeRemaining(from.estimatedTimeRemaining());
    }

    public GitLabBatchedBackgroundMigrationBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder jobClassName(final String jobClassName) {
        this.jobClassName = jobClassName;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder tableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder columnName(final String columnName) {
        this.columnName = columnName;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder status(final GitLabBatchedBackgroundMigrationStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder progress(final Double progress) {
        this.progress = progress;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBatchedBackgroundMigrationBuilder estimatedTimeRemaining(final String estimatedTimeRemaining) {
        this.estimatedTimeRemaining = estimatedTimeRemaining;
        return this;
    }

    public GitLabBatchedBackgroundMigration build() {
        return new GitLabBatchedBackgroundMigration(id, jobClassName, tableName, columnName, status, progress, createdAt, estimatedTimeRemaining);
    }
}

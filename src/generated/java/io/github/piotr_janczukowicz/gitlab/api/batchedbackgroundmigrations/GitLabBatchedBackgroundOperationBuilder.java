package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBatchedBackgroundOperationBuilder {

    private String id;
    private Integer partition;
    private String jobClassName;
    private String tableName;
    private String columnName;
    private String status;
    private Instant createdAt;
    private Instant startedAt;
    private Instant finishedAt;
    private Instant onHoldUntil;

    private GitLabBatchedBackgroundOperationBuilder() {}

    public static GitLabBatchedBackgroundOperationBuilder builder() {
        return new GitLabBatchedBackgroundOperationBuilder();
    }

    public static GitLabBatchedBackgroundOperationBuilder builder(final GitLabBatchedBackgroundOperation from) {
        return new GitLabBatchedBackgroundOperationBuilder()
                .id(from.id())
                .partition(from.partition())
                .jobClassName(from.jobClassName())
                .tableName(from.tableName())
                .columnName(from.columnName())
                .status(from.status())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .onHoldUntil(from.onHoldUntil());
    }

    public GitLabBatchedBackgroundOperationBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder partition(final Integer partition) {
        this.partition = partition;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder jobClassName(final String jobClassName) {
        this.jobClassName = jobClassName;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder tableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder columnName(final String columnName) {
        this.columnName = columnName;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabBatchedBackgroundOperationBuilder onHoldUntil(final Instant onHoldUntil) {
        this.onHoldUntil = onHoldUntil;
        return this;
    }

    public GitLabBatchedBackgroundOperation build() {
        return new GitLabBatchedBackgroundOperation(id, partition, jobClassName, tableName, columnName, status, createdAt, startedAt, finishedAt, onHoldUntil);
    }
}

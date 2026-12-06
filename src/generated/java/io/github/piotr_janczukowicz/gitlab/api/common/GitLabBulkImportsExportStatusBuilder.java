package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabBulkImportsExportStatusBuilder {

    private String relation;
    private GitLabBulkImportsExportStatusStatus status;
    private String error;
    private Instant updatedAt;
    private Boolean batched;
    private Integer batchesCount;
    private Integer totalObjectsCount;
    private List<GitLabBulkImportsExportBatchStatus> batches;

    private GitLabBulkImportsExportStatusBuilder() {}

    public static GitLabBulkImportsExportStatusBuilder builder() {
        return new GitLabBulkImportsExportStatusBuilder();
    }

    public static GitLabBulkImportsExportStatusBuilder builder(final GitLabBulkImportsExportStatus from) {
        return new GitLabBulkImportsExportStatusBuilder()
                .relation(from.relation())
                .status(from.status())
                .error(from.error())
                .updatedAt(from.updatedAt())
                .batched(from.batched())
                .batchesCount(from.batchesCount())
                .totalObjectsCount(from.totalObjectsCount())
                .batches(from.batches());
    }

    public GitLabBulkImportsExportStatusBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder status(final GitLabBulkImportsExportStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder batched(final Boolean batched) {
        this.batched = batched;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder batchesCount(final Integer batchesCount) {
        this.batchesCount = batchesCount;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder totalObjectsCount(final Integer totalObjectsCount) {
        this.totalObjectsCount = totalObjectsCount;
        return this;
    }

    public GitLabBulkImportsExportStatusBuilder batches(final List<GitLabBulkImportsExportBatchStatus> batches) {
        this.batches = batches;
        return this;
    }

    public GitLabBulkImportsExportStatus build() {
        return new GitLabBulkImportsExportStatus(relation, status, error, updatedAt, batched, batchesCount, totalObjectsCount, batches);
    }
}

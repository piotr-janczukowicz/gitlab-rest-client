package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBulkImportsExportBatchStatusBuilder {

    private GitLabBulkImportsExportBatchStatusStatus status;
    private Integer batchNumber;
    private Integer objectsCount;
    private String error;
    private Instant updatedAt;

    private GitLabBulkImportsExportBatchStatusBuilder() {}

    public static GitLabBulkImportsExportBatchStatusBuilder builder() {
        return new GitLabBulkImportsExportBatchStatusBuilder();
    }

    public static GitLabBulkImportsExportBatchStatusBuilder builder(final GitLabBulkImportsExportBatchStatus from) {
        return new GitLabBulkImportsExportBatchStatusBuilder()
                .status(from.status())
                .batchNumber(from.batchNumber())
                .objectsCount(from.objectsCount())
                .error(from.error())
                .updatedAt(from.updatedAt());
    }

    public GitLabBulkImportsExportBatchStatusBuilder status(final GitLabBulkImportsExportBatchStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBulkImportsExportBatchStatusBuilder batchNumber(final Integer batchNumber) {
        this.batchNumber = batchNumber;
        return this;
    }

    public GitLabBulkImportsExportBatchStatusBuilder objectsCount(final Integer objectsCount) {
        this.objectsCount = objectsCount;
        return this;
    }

    public GitLabBulkImportsExportBatchStatusBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitLabBulkImportsExportBatchStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabBulkImportsExportBatchStatus build() {
        return new GitLabBulkImportsExportBatchStatus(status, batchNumber, objectsCount, error, updatedAt);
    }
}

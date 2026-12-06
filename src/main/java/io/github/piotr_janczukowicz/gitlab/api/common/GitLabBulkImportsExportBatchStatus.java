package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImportsExportBatchStatus(
        @Nullable GitLabBulkImportsExportBatchStatusStatus status,
        @Nullable Integer batchNumber,
        @Nullable Integer objectsCount,
        @Nullable String error,
        @Nullable Instant updatedAt) {}

package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImportsExportStatus(
        @Nullable String relation,
        @Nullable GitLabBulkImportsExportStatusStatus status,
        @Nullable String error,
        @Nullable Instant updatedAt,
        @Nullable Boolean batched,
        @Nullable Integer batchesCount,
        @Nullable Integer totalObjectsCount,
        @Nullable List<GitLabBulkImportsExportBatchStatus> batches)
        implements GitLabProjectRelationsExportGetStatusVariants,
                GitLabGroupImportAndExportGetExportRelationsStatusVariants {}

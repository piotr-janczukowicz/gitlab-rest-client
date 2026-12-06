package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportOfflineExport(
        @Nullable Long id,
        @Nullable GitLabImportOfflineExportStatus status,
        @Nullable String sourceHostname,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean hasFailures,
        @Nullable String bucket,
        @Nullable String exportPrefix) {}

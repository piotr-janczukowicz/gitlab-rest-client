package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportOfflineImport(
        @Nullable Long id,
        @Nullable GitLabImportOfflineImportStatus status,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean hasFailures,
        @Nullable String bucket,
        @Nullable String exportPrefix) {}

package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImport(
        @Nullable Long id,
        @Nullable GitLabBulkImportStatus status,
        @Nullable String sourceType,
        @Nullable String sourceUrl,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean hasFailures) {}

package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBatchedBackgroundMigration(
        @Nullable String id,
        @Nullable String jobClassName,
        @Nullable String tableName,
        @Nullable String columnName,
        @Nullable GitLabBatchedBackgroundMigrationStatus status,
        @Nullable Double progress,
        @Nullable Instant createdAt,
        @Nullable String estimatedTimeRemaining) {}

package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBatchedBackgroundOperation(
        @Nullable String id,
        @Nullable Integer partition,
        @Nullable String jobClassName,
        @Nullable String tableName,
        @Nullable String columnName,
        @Nullable String status,
        @Nullable Instant createdAt,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Instant onHoldUntil) {}

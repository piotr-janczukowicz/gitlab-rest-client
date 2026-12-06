package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiPipeline(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String sha,
        @Nullable String ref,
        @Nullable GitLabPipelineStatus status,
        @Nullable String source,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String webUrl,
        @Nullable String beforeSha,
        @Nullable Boolean tag,
        @Nullable String yamlErrors,
        @Nullable GitLabUserBasic user,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Instant committedAt,
        @Nullable Integer duration,
        @Nullable Integer queuedDuration,
        @Nullable Double coverage,
        @Nullable GitLabDetailedStatusEntity detailedStatus,
        @Nullable Boolean archived) {}

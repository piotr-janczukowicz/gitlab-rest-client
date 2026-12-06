package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiPipelineWithMetadata(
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
        @Nullable String coverage,
        @Nullable GitLabDetailedStatusEntity detailedStatus,
        @Nullable Boolean archived,
        @Nullable String name) {}

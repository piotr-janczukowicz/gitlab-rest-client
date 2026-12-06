package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiUserPipeline(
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
        @Nullable String name,
        @Nullable GitLabProjectIdentity project,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Integer duration,
        @Nullable Integer queuedDuration,
        @Nullable GitLabDetailedStatusEntity detailedStatus,
        @Nullable GitLabCiPipelineMergeRequest mergeRequest) {}

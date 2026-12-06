package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobBasic(
        @Nullable Long id,
        @Nullable GitLabJobStatus status,
        @Nullable String stage,
        @Nullable String name,
        @Nullable String ref,
        @Nullable Boolean tag,
        @Nullable Double coverage,
        @Nullable Boolean allowFailure,
        @Nullable Instant createdAt,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Instant erasedAt,
        @Nullable Double duration,
        @Nullable Double queuedDuration,
        @Nullable GitLabUser user,
        @Nullable GitLabCommit commit,
        @Nullable GitLabCiPipelineBasic pipeline,
        @Nullable String failureReason,
        @Nullable String webUrl,
        @Nullable GitLabCiJobBasicProject project) {}

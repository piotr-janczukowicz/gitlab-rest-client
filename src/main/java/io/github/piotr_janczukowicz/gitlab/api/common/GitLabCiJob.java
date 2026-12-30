package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabCiJob(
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
        @Nullable GitLabCiJobProject project,
        @Nullable GitLabCiJobArtifactFile artifactsFile,
        @Nullable List<GitLabCiJobArtifact> artifacts,
        @Nullable GitLabCiRunner runner,
        @Nullable GitLabCiRunnerManager runnerManager,
        @Nullable Instant artifactsExpireAt,
        @Nullable Boolean archived,
        @Nullable List<String> tagList)
        implements GitLabProjectJobsPlayVariants {}

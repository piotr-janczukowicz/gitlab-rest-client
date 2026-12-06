package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestDiff(
        @Nullable Long id,
        @Nullable String headCommitSha,
        @Nullable String baseCommitSha,
        @Nullable String startCommitSha,
        @Nullable Instant createdAt,
        @Nullable Long mergeRequestId,
        @Nullable String state,
        @Nullable String realSize,
        @Nullable String patchIdSha) {}

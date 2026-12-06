package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestDiffFull(
        @Nullable Long id,
        @Nullable String headCommitSha,
        @Nullable String baseCommitSha,
        @Nullable String startCommitSha,
        @Nullable Instant createdAt,
        @Nullable Long mergeRequestId,
        @Nullable String state,
        @Nullable String realSize,
        @Nullable String patchIdSha,
        @Nullable List<GitLabCommit> commits,
        @Nullable List<GitLabDiff> diffs) {}

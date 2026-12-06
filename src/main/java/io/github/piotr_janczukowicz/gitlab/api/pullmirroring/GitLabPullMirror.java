package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPullMirror(
        @Nullable Long id,
        @Nullable String updateStatus,
        @Nullable String url,
        @Nullable String lastError,
        @Nullable Instant lastUpdateAt,
        @Nullable Instant lastUpdateStartedAt,
        @Nullable Instant lastSuccessfulUpdateAt,
        @Nullable Boolean enabled,
        @Nullable Boolean mirrorTriggerBuilds,
        @Nullable Boolean onlyMirrorProtectedBranches,
        @Nullable Boolean mirrorOverwritesDivergedBranches,
        @Nullable String mirrorBranchRegex) {}

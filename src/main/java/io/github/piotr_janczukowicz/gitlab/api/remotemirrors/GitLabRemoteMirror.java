package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRemoteMirror(
        @Nullable Long id,
        @Nullable Boolean enabled,
        @Nullable String url,
        @Nullable GitLabRemoteMirrorUpdateStatus updateStatus,
        @Nullable Instant lastUpdateAt,
        @Nullable Instant lastUpdateStartedAt,
        @Nullable Instant lastSuccessfulUpdateAt,
        @Nullable String lastError,
        @Nullable Boolean onlyProtectedBranches,
        @Nullable Boolean keepDivergentRefs,
        @Nullable GitLabRemoteMirrorAuthMethod authMethod,
        @Nullable List<GitLabMirrorHostKey> hostKeys,
        @Nullable String mirrorBranchRegex) {}

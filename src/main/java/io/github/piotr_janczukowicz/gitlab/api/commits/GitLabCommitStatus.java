package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCommitStatus(
        @Nullable Long id,
        @Nullable String sha,
        @Nullable String ref,
        @Nullable String status,
        @Nullable String name,
        @Nullable String targetUrl,
        @Nullable String description,
        @Nullable Instant createdAt,
        @Nullable Instant startedAt,
        @Nullable Instant finishedAt,
        @Nullable Boolean allowFailure,
        @Nullable Double coverage,
        @Nullable Long pipelineId,
        @Nullable GitLabUserBasic author) {}

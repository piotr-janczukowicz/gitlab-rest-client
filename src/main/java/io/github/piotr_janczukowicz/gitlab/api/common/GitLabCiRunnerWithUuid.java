package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerWithUuid(
        @Nullable Long id,
        @Nullable String description,
        @Deprecated @Nullable String ipAddress,
        @Deprecated @Nullable Boolean active,
        @Nullable Boolean paused,
        @Nullable Boolean isShared,
        @Nullable GitLabRunnerType runnerType,
        @Nullable String name,
        @Nullable Boolean online,
        @Nullable GitLabUserBasic createdBy,
        @Nullable Instant createdAt,
        @Nullable String status,
        @Nullable GitLabCiRunnerWithUuidJobExecutionStatus jobExecutionStatus,
        @Nullable String uuid) {}

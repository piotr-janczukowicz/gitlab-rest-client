package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerManager(
        @Nullable Long id,
        @Nullable String systemId,
        @Nullable String version,
        @Nullable String revision,
        @Nullable String platform,
        @Nullable String architecture,

        @Nullable Instant createdAt,
        @Nullable Instant contactedAt,
        @Nullable String ipAddress,
        @Nullable String status,
        @Nullable GitLabCiRunnerManagerJobExecutionStatus jobExecutionStatus) {}

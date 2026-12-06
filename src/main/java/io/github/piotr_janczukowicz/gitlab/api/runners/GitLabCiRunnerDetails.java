package io.github.piotr_janczukowicz.gitlab.api.runners;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerDetails(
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
        @Nullable GitLabCiRunnerDetailsJobExecutionStatus jobExecutionStatus,
        @Nullable String uuid,
        @Nullable List<String> tagList,
        @Nullable Boolean runUntagged,
        @Nullable Boolean locked,
        @Nullable Integer maximumTimeout,
        @Nullable String accessLevel,
        @Nullable Instant tokenExpiresAt,
        @Deprecated @Nullable String version,
        @Deprecated @Nullable String revision,
        @Deprecated @Nullable String platform,
        @Deprecated @Nullable String architecture,

        @Nullable Instant contactedAt,
        @Nullable String maintenanceNote,
        @Nullable List<GitLabBasicProjectDetails> projects,
        @Nullable List<GitLabBasicGroupDetails> groups) {}

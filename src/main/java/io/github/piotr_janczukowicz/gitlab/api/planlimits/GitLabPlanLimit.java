package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPlanLimit(
        @Nullable Long cargoMaxFileSize,
        @Nullable Integer ciInstanceLevelVariables,
        @Nullable Long ciPipelineSize,
        @Nullable Integer ciPipelineVariablesCount,
        @Nullable Long ciVariableValueSize,
        @Nullable Long ciVariableFileValueSize,
        @Nullable Integer ciActiveJobs,
        @Nullable Integer ciProjectSubscriptions,
        @Nullable Integer ciPipelineSchedules,
        @Nullable Integer ciNeedsSizeLimit,
        @Nullable Integer ciJobVariablesCount,
        @Nullable Integer ciProjectVariablesCount,
        @Nullable Integer ciGroupVariablesCount,
        @Nullable Integer ciPipelineScheduleVariablesCount,
        @Nullable Integer ciRegisteredGroupRunners,
        @Nullable Integer ciRegisteredProjectRunners,
        @Nullable Long conanMaxFileSize,
        @Nullable Integer dotenvVariables,
        @Nullable Long dotenvSize,
        @Nullable Integer draftNotesPerMergeRequest,
        @Nullable Integer enforcementLimit,
        @Nullable Long genericPackagesMaxFileSize,
        @Nullable Long helmMaxFileSize,

        @Nullable Map<String, Object> limitsHistory,
        @Nullable Long mavenMaxFileSize,
        @Nullable Integer notificationLimit,
        @Nullable Long npmMaxFileSize,
        @Nullable Long nugetMaxFileSize,
        @Nullable Integer organizationHooks,
        @Nullable Long pipelineHierarchySize,
        @Nullable Long pypiMaxFileSize,
        @Nullable Integer serviceDeskOutboundEmailsPerHour,
        @Nullable Integer serviceDeskOutboundEmailsPerDay,
        @Nullable Long swiftMaxFileSize,
        @Nullable Long terraformModuleMaxFileSize,
        @Nullable Integer storageSizeLimit,
        @Nullable Integer webHookCalls,
        @Nullable Integer webHookCallsLow,
        @Nullable Integer webHookCallsMid,
        @Nullable Integer integrationExecutions,
        @Nullable Integer integrationExecutionsDatadog,
        @Nullable Integer maxPipelinesPerMergeTrain) {}

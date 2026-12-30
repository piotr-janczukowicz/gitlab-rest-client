package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPlanLimitsUpdatePayload(
        GitLabPlanLimitsUpdatePlanName planName,
        @Nullable Integer aiProjectMemoriesPerUser,
        @Nullable Long cargoMaxFileSize,
        @Nullable Integer ciInstanceLevelVariables,
        @Nullable Integer ciPipelineInputsCount,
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
        @Nullable Integer dapConcurrentSessions,
        @Nullable Long dotenvSize,
        @Nullable Integer dotenvVariables,
        @Nullable Integer draftNotesPerMergeRequest,
        @Nullable Integer enforcementLimit,
        @Nullable Long genericPackagesMaxFileSize,
        @Nullable Integer gitEgressBytesPerMonth,
        @Nullable GitLabPlanLimitsUpdateGitEgressLimitMode gitEgressLimitMode,
        @Nullable Long helmMaxFileSize,
        @Nullable Long mavenMaxFileSize,
        @Nullable Integer notificationLimit,
        @Nullable Long npmMaxFileSize,
        @Nullable Long nugetMaxFileSize,
        @Nullable Integer organizationHooks,
        @Nullable Long pypiMaxFileSize,
        @Nullable Integer serviceDeskOutboundEmailsPerHour,
        @Nullable Integer serviceDeskOutboundEmailsPerDay,
        @Nullable Long swiftMaxFileSize,
        @Nullable Long terraformModuleMaxFileSize,
        @Nullable Integer storageSizeLimit,
        @Nullable Long pipelineHierarchySize,
        @Nullable Integer webHookCalls,
        @Nullable Integer webHookCallsLow,
        @Nullable Integer webHookCallsMid,
        @Nullable Integer integrationExecutions,
        @Nullable Integer integrationExecutionsDatadog,
        @Nullable Integer maxPipelinesPerMergeTrain) {
    public GitLabPlanLimitsUpdatePayload {
        requireNonNull(planName, "planName");
        requireBetween(ciPipelineInputsCount, 0, 500, "ciPipelineInputsCount");
    }
}

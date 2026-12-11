package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import java.util.Map;

public final class PlanLimitsCatalogFixtures {

    private PlanLimitsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabPlanLimit planLimit() {
        return GitLabPlanLimitBuilder.builder()
                .cargoMaxFileSize(3_000_000_000L)
                .ciInstanceLevelVariables(1)
                .ciPipelineSize(3_000_000_000L)
                .ciPipelineVariablesCount(1)
                .ciVariableValueSize(3_000_000_000L)
                .ciVariableFileValueSize(3_000_000_000L)
                .ciActiveJobs(1)
                .ciProjectSubscriptions(1)
                .ciPipelineSchedules(1)
                .ciNeedsSizeLimit(1)
                .ciJobVariablesCount(1)
                .ciProjectVariablesCount(1)
                .ciGroupVariablesCount(1)
                .ciPipelineScheduleVariablesCount(1)
                .ciRegisteredGroupRunners(1)
                .ciRegisteredProjectRunners(1)
                .conanMaxFileSize(3_000_000_000L)
                .dotenvVariables(1)
                .dotenvSize(3_000_000_000L)
                .draftNotesPerMergeRequest(1)
                .enforcementLimit(1)
                .genericPackagesMaxFileSize(3_000_000_000L)
                .helmMaxFileSize(3_000_000_000L)
                .limitsHistory(Map.of("key", "value"))
                .mavenMaxFileSize(3_000_000_000L)
                .notificationLimit(1)
                .npmMaxFileSize(3_000_000_000L)
                .nugetMaxFileSize(3_000_000_000L)
                .organizationHooks(1)
                .pipelineHierarchySize(3_000_000_000L)
                .pypiMaxFileSize(3_000_000_000L)
                .serviceDeskOutboundEmailsPerHour(1)
                .serviceDeskOutboundEmailsPerDay(1)
                .swiftMaxFileSize(3_000_000_000L)
                .terraformModuleMaxFileSize(3_000_000_000L)
                .storageSizeLimit(1)
                .webHookCalls(1)
                .webHookCallsLow(1)
                .webHookCallsMid(1)
                .integrationExecutions(1)
                .integrationExecutionsDatadog(1)
                .maxPipelinesPerMergeTrain(1)
                .build();
    }

    public static GitLabPlanLimitsGetFilter planLimitsGetFilter() {
        return GitLabPlanLimitsGetFilterBuilder.builder()
                .planName(GitLabPlanLimitsGetPlanName.DEFAULT)
                .build();
    }

    public static GitLabPlanLimitsUpdatePayload planLimitsUpdatePayload() {
        return GitLabPlanLimitsUpdatePayloadBuilder.builder()
                .planName(GitLabPlanLimitsUpdatePlanName.DEFAULT)
                .cargoMaxFileSize(3_000_000_000L)
                .ciInstanceLevelVariables(1)
                .ciPipelineSize(3_000_000_000L)
                .ciPipelineVariablesCount(1)
                .ciVariableValueSize(3_000_000_000L)
                .ciVariableFileValueSize(3_000_000_000L)
                .ciActiveJobs(1)
                .ciProjectSubscriptions(1)
                .ciPipelineSchedules(1)
                .ciNeedsSizeLimit(1)
                .ciJobVariablesCount(1)
                .ciProjectVariablesCount(1)
                .ciGroupVariablesCount(1)
                .ciPipelineScheduleVariablesCount(1)
                .ciRegisteredGroupRunners(1)
                .ciRegisteredProjectRunners(1)
                .conanMaxFileSize(3_000_000_000L)
                .dotenvSize(3_000_000_000L)
                .dotenvVariables(1)
                .draftNotesPerMergeRequest(1)
                .enforcementLimit(1)
                .genericPackagesMaxFileSize(3_000_000_000L)
                .helmMaxFileSize(3_000_000_000L)
                .mavenMaxFileSize(3_000_000_000L)
                .notificationLimit(1)
                .npmMaxFileSize(3_000_000_000L)
                .nugetMaxFileSize(3_000_000_000L)
                .organizationHooks(1)
                .pypiMaxFileSize(3_000_000_000L)
                .serviceDeskOutboundEmailsPerHour(1)
                .serviceDeskOutboundEmailsPerDay(1)
                .swiftMaxFileSize(3_000_000_000L)
                .terraformModuleMaxFileSize(3_000_000_000L)
                .storageSizeLimit(1)
                .pipelineHierarchySize(3_000_000_000L)
                .webHookCalls(1)
                .webHookCallsLow(1)
                .webHookCallsMid(1)
                .integrationExecutions(1)
                .integrationExecutionsDatadog(1)
                .maxPipelinesPerMergeTrain(1)
                .build();
    }
}

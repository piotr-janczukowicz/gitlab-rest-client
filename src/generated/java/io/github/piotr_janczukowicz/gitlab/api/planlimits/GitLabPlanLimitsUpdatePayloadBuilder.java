package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPlanLimitsUpdatePayloadBuilder {

    private GitLabPlanLimitsUpdatePlanName planName;
    private Integer aiProjectMemoriesPerUser;
    private Long cargoMaxFileSize;
    private Integer ciInstanceLevelVariables;
    private Integer ciPipelineInputsCount;
    private Long ciPipelineSize;
    private Integer ciPipelineVariablesCount;
    private Long ciVariableValueSize;
    private Long ciVariableFileValueSize;
    private Integer ciActiveJobs;
    private Integer ciProjectSubscriptions;
    private Integer ciPipelineSchedules;
    private Integer ciNeedsSizeLimit;
    private Integer ciJobVariablesCount;
    private Integer ciProjectVariablesCount;
    private Integer ciGroupVariablesCount;
    private Integer ciPipelineScheduleVariablesCount;
    private Integer ciRegisteredGroupRunners;
    private Integer ciRegisteredProjectRunners;
    private Long conanMaxFileSize;
    private Integer dapConcurrentSessions;
    private Long dotenvSize;
    private Integer dotenvVariables;
    private Integer draftNotesPerMergeRequest;
    private Integer enforcementLimit;
    private Long genericPackagesMaxFileSize;
    private Integer gitEgressBytesPerMonth;
    private GitLabPlanLimitsUpdateGitEgressLimitMode gitEgressLimitMode;
    private Long helmMaxFileSize;
    private Long mavenMaxFileSize;
    private Integer notificationLimit;
    private Long npmMaxFileSize;
    private Long nugetMaxFileSize;
    private Integer organizationHooks;
    private Long pypiMaxFileSize;
    private Integer serviceDeskOutboundEmailsPerHour;
    private Integer serviceDeskOutboundEmailsPerDay;
    private Long swiftMaxFileSize;
    private Long terraformModuleMaxFileSize;
    private Integer storageSizeLimit;
    private Long pipelineHierarchySize;
    private Integer webHookCalls;
    private Integer webHookCallsLow;
    private Integer webHookCallsMid;
    private Integer integrationExecutions;
    private Integer integrationExecutionsDatadog;
    private Integer maxPipelinesPerMergeTrain;

    private GitLabPlanLimitsUpdatePayloadBuilder() {}

    public static GitLabPlanLimitsUpdatePayloadBuilder builder() {
        return new GitLabPlanLimitsUpdatePayloadBuilder();
    }

    public static GitLabPlanLimitsUpdatePayloadBuilder builder(final GitLabPlanLimitsUpdatePayload from) {
        return new GitLabPlanLimitsUpdatePayloadBuilder()
                .planName(from.planName())
                .aiProjectMemoriesPerUser(from.aiProjectMemoriesPerUser())
                .cargoMaxFileSize(from.cargoMaxFileSize())
                .ciInstanceLevelVariables(from.ciInstanceLevelVariables())
                .ciPipelineInputsCount(from.ciPipelineInputsCount())
                .ciPipelineSize(from.ciPipelineSize())
                .ciPipelineVariablesCount(from.ciPipelineVariablesCount())
                .ciVariableValueSize(from.ciVariableValueSize())
                .ciVariableFileValueSize(from.ciVariableFileValueSize())
                .ciActiveJobs(from.ciActiveJobs())
                .ciProjectSubscriptions(from.ciProjectSubscriptions())
                .ciPipelineSchedules(from.ciPipelineSchedules())
                .ciNeedsSizeLimit(from.ciNeedsSizeLimit())
                .ciJobVariablesCount(from.ciJobVariablesCount())
                .ciProjectVariablesCount(from.ciProjectVariablesCount())
                .ciGroupVariablesCount(from.ciGroupVariablesCount())
                .ciPipelineScheduleVariablesCount(from.ciPipelineScheduleVariablesCount())
                .ciRegisteredGroupRunners(from.ciRegisteredGroupRunners())
                .ciRegisteredProjectRunners(from.ciRegisteredProjectRunners())
                .conanMaxFileSize(from.conanMaxFileSize())
                .dapConcurrentSessions(from.dapConcurrentSessions())
                .dotenvSize(from.dotenvSize())
                .dotenvVariables(from.dotenvVariables())
                .draftNotesPerMergeRequest(from.draftNotesPerMergeRequest())
                .enforcementLimit(from.enforcementLimit())
                .genericPackagesMaxFileSize(from.genericPackagesMaxFileSize())
                .gitEgressBytesPerMonth(from.gitEgressBytesPerMonth())
                .gitEgressLimitMode(from.gitEgressLimitMode())
                .helmMaxFileSize(from.helmMaxFileSize())
                .mavenMaxFileSize(from.mavenMaxFileSize())
                .notificationLimit(from.notificationLimit())
                .npmMaxFileSize(from.npmMaxFileSize())
                .nugetMaxFileSize(from.nugetMaxFileSize())
                .organizationHooks(from.organizationHooks())
                .pypiMaxFileSize(from.pypiMaxFileSize())
                .serviceDeskOutboundEmailsPerHour(from.serviceDeskOutboundEmailsPerHour())
                .serviceDeskOutboundEmailsPerDay(from.serviceDeskOutboundEmailsPerDay())
                .swiftMaxFileSize(from.swiftMaxFileSize())
                .terraformModuleMaxFileSize(from.terraformModuleMaxFileSize())
                .storageSizeLimit(from.storageSizeLimit())
                .pipelineHierarchySize(from.pipelineHierarchySize())
                .webHookCalls(from.webHookCalls())
                .webHookCallsLow(from.webHookCallsLow())
                .webHookCallsMid(from.webHookCallsMid())
                .integrationExecutions(from.integrationExecutions())
                .integrationExecutionsDatadog(from.integrationExecutionsDatadog())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain());
    }

    public GitLabPlanLimitsUpdatePayloadBuilder planName(final GitLabPlanLimitsUpdatePlanName planName) {
        this.planName = planName;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder aiProjectMemoriesPerUser(final Integer aiProjectMemoriesPerUser) {
        this.aiProjectMemoriesPerUser = aiProjectMemoriesPerUser;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder cargoMaxFileSize(final Long cargoMaxFileSize) {
        this.cargoMaxFileSize = cargoMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciInstanceLevelVariables(final Integer ciInstanceLevelVariables) {
        this.ciInstanceLevelVariables = ciInstanceLevelVariables;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciPipelineInputsCount(final Integer ciPipelineInputsCount) {
        this.ciPipelineInputsCount = ciPipelineInputsCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciPipelineSize(final Long ciPipelineSize) {
        this.ciPipelineSize = ciPipelineSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciPipelineVariablesCount(final Integer ciPipelineVariablesCount) {
        this.ciPipelineVariablesCount = ciPipelineVariablesCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciVariableValueSize(final Long ciVariableValueSize) {
        this.ciVariableValueSize = ciVariableValueSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciVariableFileValueSize(final Long ciVariableFileValueSize) {
        this.ciVariableFileValueSize = ciVariableFileValueSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciActiveJobs(final Integer ciActiveJobs) {
        this.ciActiveJobs = ciActiveJobs;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciProjectSubscriptions(final Integer ciProjectSubscriptions) {
        this.ciProjectSubscriptions = ciProjectSubscriptions;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciPipelineSchedules(final Integer ciPipelineSchedules) {
        this.ciPipelineSchedules = ciPipelineSchedules;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciNeedsSizeLimit(final Integer ciNeedsSizeLimit) {
        this.ciNeedsSizeLimit = ciNeedsSizeLimit;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciJobVariablesCount(final Integer ciJobVariablesCount) {
        this.ciJobVariablesCount = ciJobVariablesCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciProjectVariablesCount(final Integer ciProjectVariablesCount) {
        this.ciProjectVariablesCount = ciProjectVariablesCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciGroupVariablesCount(final Integer ciGroupVariablesCount) {
        this.ciGroupVariablesCount = ciGroupVariablesCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciPipelineScheduleVariablesCount(final Integer ciPipelineScheduleVariablesCount) {
        this.ciPipelineScheduleVariablesCount = ciPipelineScheduleVariablesCount;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciRegisteredGroupRunners(final Integer ciRegisteredGroupRunners) {
        this.ciRegisteredGroupRunners = ciRegisteredGroupRunners;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder ciRegisteredProjectRunners(final Integer ciRegisteredProjectRunners) {
        this.ciRegisteredProjectRunners = ciRegisteredProjectRunners;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder conanMaxFileSize(final Long conanMaxFileSize) {
        this.conanMaxFileSize = conanMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder dapConcurrentSessions(final Integer dapConcurrentSessions) {
        this.dapConcurrentSessions = dapConcurrentSessions;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder dotenvSize(final Long dotenvSize) {
        this.dotenvSize = dotenvSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder dotenvVariables(final Integer dotenvVariables) {
        this.dotenvVariables = dotenvVariables;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder draftNotesPerMergeRequest(final Integer draftNotesPerMergeRequest) {
        this.draftNotesPerMergeRequest = draftNotesPerMergeRequest;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder enforcementLimit(final Integer enforcementLimit) {
        this.enforcementLimit = enforcementLimit;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder genericPackagesMaxFileSize(final Long genericPackagesMaxFileSize) {
        this.genericPackagesMaxFileSize = genericPackagesMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder gitEgressBytesPerMonth(final Integer gitEgressBytesPerMonth) {
        this.gitEgressBytesPerMonth = gitEgressBytesPerMonth;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder gitEgressLimitMode(final GitLabPlanLimitsUpdateGitEgressLimitMode gitEgressLimitMode) {
        this.gitEgressLimitMode = gitEgressLimitMode;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder helmMaxFileSize(final Long helmMaxFileSize) {
        this.helmMaxFileSize = helmMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder mavenMaxFileSize(final Long mavenMaxFileSize) {
        this.mavenMaxFileSize = mavenMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder notificationLimit(final Integer notificationLimit) {
        this.notificationLimit = notificationLimit;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder npmMaxFileSize(final Long npmMaxFileSize) {
        this.npmMaxFileSize = npmMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder nugetMaxFileSize(final Long nugetMaxFileSize) {
        this.nugetMaxFileSize = nugetMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder organizationHooks(final Integer organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder pypiMaxFileSize(final Long pypiMaxFileSize) {
        this.pypiMaxFileSize = pypiMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder serviceDeskOutboundEmailsPerHour(final Integer serviceDeskOutboundEmailsPerHour) {
        this.serviceDeskOutboundEmailsPerHour = serviceDeskOutboundEmailsPerHour;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder serviceDeskOutboundEmailsPerDay(final Integer serviceDeskOutboundEmailsPerDay) {
        this.serviceDeskOutboundEmailsPerDay = serviceDeskOutboundEmailsPerDay;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder swiftMaxFileSize(final Long swiftMaxFileSize) {
        this.swiftMaxFileSize = swiftMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder terraformModuleMaxFileSize(final Long terraformModuleMaxFileSize) {
        this.terraformModuleMaxFileSize = terraformModuleMaxFileSize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder storageSizeLimit(final Integer storageSizeLimit) {
        this.storageSizeLimit = storageSizeLimit;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder pipelineHierarchySize(final Long pipelineHierarchySize) {
        this.pipelineHierarchySize = pipelineHierarchySize;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder webHookCalls(final Integer webHookCalls) {
        this.webHookCalls = webHookCalls;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder webHookCallsLow(final Integer webHookCallsLow) {
        this.webHookCallsLow = webHookCallsLow;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder webHookCallsMid(final Integer webHookCallsMid) {
        this.webHookCallsMid = webHookCallsMid;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder integrationExecutions(final Integer integrationExecutions) {
        this.integrationExecutions = integrationExecutions;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder integrationExecutionsDatadog(final Integer integrationExecutionsDatadog) {
        this.integrationExecutionsDatadog = integrationExecutionsDatadog;
        return this;
    }

    public GitLabPlanLimitsUpdatePayloadBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabPlanLimitsUpdatePayload build() {
        return new GitLabPlanLimitsUpdatePayload(planName, aiProjectMemoriesPerUser, cargoMaxFileSize, ciInstanceLevelVariables, ciPipelineInputsCount, ciPipelineSize, ciPipelineVariablesCount, ciVariableValueSize, ciVariableFileValueSize, ciActiveJobs, ciProjectSubscriptions, ciPipelineSchedules, ciNeedsSizeLimit, ciJobVariablesCount, ciProjectVariablesCount, ciGroupVariablesCount, ciPipelineScheduleVariablesCount, ciRegisteredGroupRunners, ciRegisteredProjectRunners, conanMaxFileSize, dapConcurrentSessions, dotenvSize, dotenvVariables, draftNotesPerMergeRequest, enforcementLimit, genericPackagesMaxFileSize, gitEgressBytesPerMonth, gitEgressLimitMode, helmMaxFileSize, mavenMaxFileSize, notificationLimit, npmMaxFileSize, nugetMaxFileSize, organizationHooks, pypiMaxFileSize, serviceDeskOutboundEmailsPerHour, serviceDeskOutboundEmailsPerDay, swiftMaxFileSize, terraformModuleMaxFileSize, storageSizeLimit, pipelineHierarchySize, webHookCalls, webHookCallsLow, webHookCallsMid, integrationExecutions, integrationExecutionsDatadog, maxPipelinesPerMergeTrain);
    }
}

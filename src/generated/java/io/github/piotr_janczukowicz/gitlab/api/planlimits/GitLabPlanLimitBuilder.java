package io.github.piotr_janczukowicz.gitlab.api.planlimits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPlanLimitBuilder {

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
    private Integer dotenvVariables;
    private Long dotenvSize;
    private Integer draftNotesPerMergeRequest;
    private Integer enforcementLimit;
    private Long genericPackagesMaxFileSize;
    private Integer gitEgressBytesPerMonth;
    private GitLabPlanLimitGitEgressLimitMode gitEgressLimitMode;
    private Long helmMaxFileSize;
    private Map<String, Object> limitsHistory;
    private Long mavenMaxFileSize;
    private Integer notificationLimit;
    private Long npmMaxFileSize;
    private Long nugetMaxFileSize;
    private Integer organizationHooks;
    private Long pipelineHierarchySize;
    private Long pypiMaxFileSize;
    private Integer serviceDeskOutboundEmailsPerHour;
    private Integer serviceDeskOutboundEmailsPerDay;
    private Long swiftMaxFileSize;
    private Long terraformModuleMaxFileSize;
    private Integer storageSizeLimit;
    private Integer webHookCalls;
    private Integer webHookCallsLow;
    private Integer webHookCallsMid;
    private Integer integrationExecutions;
    private Integer integrationExecutionsDatadog;
    private Integer maxPipelinesPerMergeTrain;

    private GitLabPlanLimitBuilder() {}

    public static GitLabPlanLimitBuilder builder() {
        return new GitLabPlanLimitBuilder();
    }

    public static GitLabPlanLimitBuilder builder(final GitLabPlanLimit from) {
        return new GitLabPlanLimitBuilder()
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
                .dotenvVariables(from.dotenvVariables())
                .dotenvSize(from.dotenvSize())
                .draftNotesPerMergeRequest(from.draftNotesPerMergeRequest())
                .enforcementLimit(from.enforcementLimit())
                .genericPackagesMaxFileSize(from.genericPackagesMaxFileSize())
                .gitEgressBytesPerMonth(from.gitEgressBytesPerMonth())
                .gitEgressLimitMode(from.gitEgressLimitMode())
                .helmMaxFileSize(from.helmMaxFileSize())
                .limitsHistory(from.limitsHistory())
                .mavenMaxFileSize(from.mavenMaxFileSize())
                .notificationLimit(from.notificationLimit())
                .npmMaxFileSize(from.npmMaxFileSize())
                .nugetMaxFileSize(from.nugetMaxFileSize())
                .organizationHooks(from.organizationHooks())
                .pipelineHierarchySize(from.pipelineHierarchySize())
                .pypiMaxFileSize(from.pypiMaxFileSize())
                .serviceDeskOutboundEmailsPerHour(from.serviceDeskOutboundEmailsPerHour())
                .serviceDeskOutboundEmailsPerDay(from.serviceDeskOutboundEmailsPerDay())
                .swiftMaxFileSize(from.swiftMaxFileSize())
                .terraformModuleMaxFileSize(from.terraformModuleMaxFileSize())
                .storageSizeLimit(from.storageSizeLimit())
                .webHookCalls(from.webHookCalls())
                .webHookCallsLow(from.webHookCallsLow())
                .webHookCallsMid(from.webHookCallsMid())
                .integrationExecutions(from.integrationExecutions())
                .integrationExecutionsDatadog(from.integrationExecutionsDatadog())
                .maxPipelinesPerMergeTrain(from.maxPipelinesPerMergeTrain());
    }

    public GitLabPlanLimitBuilder aiProjectMemoriesPerUser(final Integer aiProjectMemoriesPerUser) {
        this.aiProjectMemoriesPerUser = aiProjectMemoriesPerUser;
        return this;
    }

    public GitLabPlanLimitBuilder cargoMaxFileSize(final Long cargoMaxFileSize) {
        this.cargoMaxFileSize = cargoMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder ciInstanceLevelVariables(final Integer ciInstanceLevelVariables) {
        this.ciInstanceLevelVariables = ciInstanceLevelVariables;
        return this;
    }

    public GitLabPlanLimitBuilder ciPipelineInputsCount(final Integer ciPipelineInputsCount) {
        this.ciPipelineInputsCount = ciPipelineInputsCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciPipelineSize(final Long ciPipelineSize) {
        this.ciPipelineSize = ciPipelineSize;
        return this;
    }

    public GitLabPlanLimitBuilder ciPipelineVariablesCount(final Integer ciPipelineVariablesCount) {
        this.ciPipelineVariablesCount = ciPipelineVariablesCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciVariableValueSize(final Long ciVariableValueSize) {
        this.ciVariableValueSize = ciVariableValueSize;
        return this;
    }

    public GitLabPlanLimitBuilder ciVariableFileValueSize(final Long ciVariableFileValueSize) {
        this.ciVariableFileValueSize = ciVariableFileValueSize;
        return this;
    }

    public GitLabPlanLimitBuilder ciActiveJobs(final Integer ciActiveJobs) {
        this.ciActiveJobs = ciActiveJobs;
        return this;
    }

    public GitLabPlanLimitBuilder ciProjectSubscriptions(final Integer ciProjectSubscriptions) {
        this.ciProjectSubscriptions = ciProjectSubscriptions;
        return this;
    }

    public GitLabPlanLimitBuilder ciPipelineSchedules(final Integer ciPipelineSchedules) {
        this.ciPipelineSchedules = ciPipelineSchedules;
        return this;
    }

    public GitLabPlanLimitBuilder ciNeedsSizeLimit(final Integer ciNeedsSizeLimit) {
        this.ciNeedsSizeLimit = ciNeedsSizeLimit;
        return this;
    }

    public GitLabPlanLimitBuilder ciJobVariablesCount(final Integer ciJobVariablesCount) {
        this.ciJobVariablesCount = ciJobVariablesCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciProjectVariablesCount(final Integer ciProjectVariablesCount) {
        this.ciProjectVariablesCount = ciProjectVariablesCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciGroupVariablesCount(final Integer ciGroupVariablesCount) {
        this.ciGroupVariablesCount = ciGroupVariablesCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciPipelineScheduleVariablesCount(final Integer ciPipelineScheduleVariablesCount) {
        this.ciPipelineScheduleVariablesCount = ciPipelineScheduleVariablesCount;
        return this;
    }

    public GitLabPlanLimitBuilder ciRegisteredGroupRunners(final Integer ciRegisteredGroupRunners) {
        this.ciRegisteredGroupRunners = ciRegisteredGroupRunners;
        return this;
    }

    public GitLabPlanLimitBuilder ciRegisteredProjectRunners(final Integer ciRegisteredProjectRunners) {
        this.ciRegisteredProjectRunners = ciRegisteredProjectRunners;
        return this;
    }

    public GitLabPlanLimitBuilder conanMaxFileSize(final Long conanMaxFileSize) {
        this.conanMaxFileSize = conanMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder dapConcurrentSessions(final Integer dapConcurrentSessions) {
        this.dapConcurrentSessions = dapConcurrentSessions;
        return this;
    }

    public GitLabPlanLimitBuilder dotenvVariables(final Integer dotenvVariables) {
        this.dotenvVariables = dotenvVariables;
        return this;
    }

    public GitLabPlanLimitBuilder dotenvSize(final Long dotenvSize) {
        this.dotenvSize = dotenvSize;
        return this;
    }

    public GitLabPlanLimitBuilder draftNotesPerMergeRequest(final Integer draftNotesPerMergeRequest) {
        this.draftNotesPerMergeRequest = draftNotesPerMergeRequest;
        return this;
    }

    public GitLabPlanLimitBuilder enforcementLimit(final Integer enforcementLimit) {
        this.enforcementLimit = enforcementLimit;
        return this;
    }

    public GitLabPlanLimitBuilder genericPackagesMaxFileSize(final Long genericPackagesMaxFileSize) {
        this.genericPackagesMaxFileSize = genericPackagesMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder gitEgressBytesPerMonth(final Integer gitEgressBytesPerMonth) {
        this.gitEgressBytesPerMonth = gitEgressBytesPerMonth;
        return this;
    }

    public GitLabPlanLimitBuilder gitEgressLimitMode(final GitLabPlanLimitGitEgressLimitMode gitEgressLimitMode) {
        this.gitEgressLimitMode = gitEgressLimitMode;
        return this;
    }

    public GitLabPlanLimitBuilder helmMaxFileSize(final Long helmMaxFileSize) {
        this.helmMaxFileSize = helmMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder limitsHistory(final Map<String, Object> limitsHistory) {
        this.limitsHistory = limitsHistory;
        return this;
    }

    public GitLabPlanLimitBuilder mavenMaxFileSize(final Long mavenMaxFileSize) {
        this.mavenMaxFileSize = mavenMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder notificationLimit(final Integer notificationLimit) {
        this.notificationLimit = notificationLimit;
        return this;
    }

    public GitLabPlanLimitBuilder npmMaxFileSize(final Long npmMaxFileSize) {
        this.npmMaxFileSize = npmMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder nugetMaxFileSize(final Long nugetMaxFileSize) {
        this.nugetMaxFileSize = nugetMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder organizationHooks(final Integer organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitLabPlanLimitBuilder pipelineHierarchySize(final Long pipelineHierarchySize) {
        this.pipelineHierarchySize = pipelineHierarchySize;
        return this;
    }

    public GitLabPlanLimitBuilder pypiMaxFileSize(final Long pypiMaxFileSize) {
        this.pypiMaxFileSize = pypiMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder serviceDeskOutboundEmailsPerHour(final Integer serviceDeskOutboundEmailsPerHour) {
        this.serviceDeskOutboundEmailsPerHour = serviceDeskOutboundEmailsPerHour;
        return this;
    }

    public GitLabPlanLimitBuilder serviceDeskOutboundEmailsPerDay(final Integer serviceDeskOutboundEmailsPerDay) {
        this.serviceDeskOutboundEmailsPerDay = serviceDeskOutboundEmailsPerDay;
        return this;
    }

    public GitLabPlanLimitBuilder swiftMaxFileSize(final Long swiftMaxFileSize) {
        this.swiftMaxFileSize = swiftMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder terraformModuleMaxFileSize(final Long terraformModuleMaxFileSize) {
        this.terraformModuleMaxFileSize = terraformModuleMaxFileSize;
        return this;
    }

    public GitLabPlanLimitBuilder storageSizeLimit(final Integer storageSizeLimit) {
        this.storageSizeLimit = storageSizeLimit;
        return this;
    }

    public GitLabPlanLimitBuilder webHookCalls(final Integer webHookCalls) {
        this.webHookCalls = webHookCalls;
        return this;
    }

    public GitLabPlanLimitBuilder webHookCallsLow(final Integer webHookCallsLow) {
        this.webHookCallsLow = webHookCallsLow;
        return this;
    }

    public GitLabPlanLimitBuilder webHookCallsMid(final Integer webHookCallsMid) {
        this.webHookCallsMid = webHookCallsMid;
        return this;
    }

    public GitLabPlanLimitBuilder integrationExecutions(final Integer integrationExecutions) {
        this.integrationExecutions = integrationExecutions;
        return this;
    }

    public GitLabPlanLimitBuilder integrationExecutionsDatadog(final Integer integrationExecutionsDatadog) {
        this.integrationExecutionsDatadog = integrationExecutionsDatadog;
        return this;
    }

    public GitLabPlanLimitBuilder maxPipelinesPerMergeTrain(final Integer maxPipelinesPerMergeTrain) {
        this.maxPipelinesPerMergeTrain = maxPipelinesPerMergeTrain;
        return this;
    }

    public GitLabPlanLimit build() {
        return new GitLabPlanLimit(aiProjectMemoriesPerUser, cargoMaxFileSize, ciInstanceLevelVariables, ciPipelineInputsCount, ciPipelineSize, ciPipelineVariablesCount, ciVariableValueSize, ciVariableFileValueSize, ciActiveJobs, ciProjectSubscriptions, ciPipelineSchedules, ciNeedsSizeLimit, ciJobVariablesCount, ciProjectVariablesCount, ciGroupVariablesCount, ciPipelineScheduleVariablesCount, ciRegisteredGroupRunners, ciRegisteredProjectRunners, conanMaxFileSize, dapConcurrentSessions, dotenvVariables, dotenvSize, draftNotesPerMergeRequest, enforcementLimit, genericPackagesMaxFileSize, gitEgressBytesPerMonth, gitEgressLimitMode, helmMaxFileSize, limitsHistory, mavenMaxFileSize, notificationLimit, npmMaxFileSize, nugetMaxFileSize, organizationHooks, pipelineHierarchySize, pypiMaxFileSize, serviceDeskOutboundEmailsPerHour, serviceDeskOutboundEmailsPerDay, swiftMaxFileSize, terraformModuleMaxFileSize, storageSizeLimit, webHookCalls, webHookCallsLow, webHookCallsMid, integrationExecutions, integrationExecutionsDatadog, maxPipelinesPerMergeTrain);
    }
}

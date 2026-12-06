package io.github.piotr_janczukowicz.gitlab.api.sidekiqqueuesadministration;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSidekiqQueuesAdministrationDeleteFilterBuilder {

    private String organizationId;
    private String user;
    private String userId;
    private String glUserId;
    private String scopedUser;
    private String scopedUserId;
    private String project;
    private String rootNamespace;
    private String glRootNamespaceId;
    private String clientId;
    private String callerId;
    private String remoteIp;
    private String jobId;
    private String pipelineId;
    private String relatedClass;
    private String featureCategory;
    private String artifactSize;
    private String artifactUsedCdn;
    private String artifactsDependenciesSize;
    private String artifactsDependenciesCount;
    private String rootCallerId;
    private String mergeActionStatus;
    private String bulkImportEntityId;
    private String sidekiqDestinationShardRedis;
    private String kubernetesAgentId;
    private String mvccManifest;
    private String clientType;
    private String clientName;
    private String clientVersion;
    private String subscriptionPlan;
    private String aiResource;
    private String workerClass;

    private GitLabSidekiqQueuesAdministrationDeleteFilterBuilder() {}

    public static GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder() {
        return new GitLabSidekiqQueuesAdministrationDeleteFilterBuilder();
    }

    public static GitLabSidekiqQueuesAdministrationDeleteFilterBuilder builder(final GitLabSidekiqQueuesAdministrationDeleteFilter from) {
        return new GitLabSidekiqQueuesAdministrationDeleteFilterBuilder()
                .organizationId(from.organizationId())
                .user(from.user())
                .userId(from.userId())
                .glUserId(from.glUserId())
                .scopedUser(from.scopedUser())
                .scopedUserId(from.scopedUserId())
                .project(from.project())
                .rootNamespace(from.rootNamespace())
                .glRootNamespaceId(from.glRootNamespaceId())
                .clientId(from.clientId())
                .callerId(from.callerId())
                .remoteIp(from.remoteIp())
                .jobId(from.jobId())
                .pipelineId(from.pipelineId())
                .relatedClass(from.relatedClass())
                .featureCategory(from.featureCategory())
                .artifactSize(from.artifactSize())
                .artifactUsedCdn(from.artifactUsedCdn())
                .artifactsDependenciesSize(from.artifactsDependenciesSize())
                .artifactsDependenciesCount(from.artifactsDependenciesCount())
                .rootCallerId(from.rootCallerId())
                .mergeActionStatus(from.mergeActionStatus())
                .bulkImportEntityId(from.bulkImportEntityId())
                .sidekiqDestinationShardRedis(from.sidekiqDestinationShardRedis())
                .kubernetesAgentId(from.kubernetesAgentId())
                .mvccManifest(from.mvccManifest())
                .clientType(from.clientType())
                .clientName(from.clientName())
                .clientVersion(from.clientVersion())
                .subscriptionPlan(from.subscriptionPlan())
                .aiResource(from.aiResource())
                .workerClass(from.workerClass());
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder glUserId(final String glUserId) {
        this.glUserId = glUserId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder scopedUser(final String scopedUser) {
        this.scopedUser = scopedUser;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder scopedUserId(final String scopedUserId) {
        this.scopedUserId = scopedUserId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder rootNamespace(final String rootNamespace) {
        this.rootNamespace = rootNamespace;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder glRootNamespaceId(final String glRootNamespaceId) {
        this.glRootNamespaceId = glRootNamespaceId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder callerId(final String callerId) {
        this.callerId = callerId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder remoteIp(final String remoteIp) {
        this.remoteIp = remoteIp;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder jobId(final String jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder pipelineId(final String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder relatedClass(final String relatedClass) {
        this.relatedClass = relatedClass;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder featureCategory(final String featureCategory) {
        this.featureCategory = featureCategory;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder artifactSize(final String artifactSize) {
        this.artifactSize = artifactSize;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder artifactUsedCdn(final String artifactUsedCdn) {
        this.artifactUsedCdn = artifactUsedCdn;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder artifactsDependenciesSize(final String artifactsDependenciesSize) {
        this.artifactsDependenciesSize = artifactsDependenciesSize;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder artifactsDependenciesCount(final String artifactsDependenciesCount) {
        this.artifactsDependenciesCount = artifactsDependenciesCount;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder rootCallerId(final String rootCallerId) {
        this.rootCallerId = rootCallerId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder mergeActionStatus(final String mergeActionStatus) {
        this.mergeActionStatus = mergeActionStatus;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder bulkImportEntityId(final String bulkImportEntityId) {
        this.bulkImportEntityId = bulkImportEntityId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder sidekiqDestinationShardRedis(final String sidekiqDestinationShardRedis) {
        this.sidekiqDestinationShardRedis = sidekiqDestinationShardRedis;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder kubernetesAgentId(final String kubernetesAgentId) {
        this.kubernetesAgentId = kubernetesAgentId;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder mvccManifest(final String mvccManifest) {
        this.mvccManifest = mvccManifest;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder clientType(final String clientType) {
        this.clientType = clientType;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder clientName(final String clientName) {
        this.clientName = clientName;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder clientVersion(final String clientVersion) {
        this.clientVersion = clientVersion;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder subscriptionPlan(final String subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder aiResource(final String aiResource) {
        this.aiResource = aiResource;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilterBuilder workerClass(final String workerClass) {
        this.workerClass = workerClass;
        return this;
    }

    public GitLabSidekiqQueuesAdministrationDeleteFilter build() {
        return new GitLabSidekiqQueuesAdministrationDeleteFilter(organizationId, user, userId, glUserId, scopedUser, scopedUserId, project, rootNamespace, glRootNamespaceId, clientId, callerId, remoteIp, jobId, pipelineId, relatedClass, featureCategory, artifactSize, artifactUsedCdn, artifactsDependenciesSize, artifactsDependenciesCount, rootCallerId, mergeActionStatus, bulkImportEntityId, sidekiqDestinationShardRedis, kubernetesAgentId, mvccManifest, clientType, clientName, clientVersion, subscriptionPlan, aiResource, workerClass);
    }
}

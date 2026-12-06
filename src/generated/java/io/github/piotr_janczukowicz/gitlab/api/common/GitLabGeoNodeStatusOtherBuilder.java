package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGeoNodeStatusOtherBuilder {

    private String geoNodeId;
    private String projectsCount;
    private String gitFetchEventCountWeekly;
    private String gitPushEventCountWeekly;
    private String proxyRemoteRequestsEventCountWeekly;
    private String proxyLocalRequestsEventCountWeekly;
    private String repositoriesCheckedInPercentage;
    private String repositoriesCount;
    private String repositoriesCheckedCount;
    private String repositoriesCheckedFailedCount;
    private String replicationSlotsUsedInPercentage;
    private String replicationSlotsCount;
    private String replicationSlotsUsedCount;
    private String replicationSlotsMaxRetainedWalBytes;
    private String healthy;
    private String health;
    private String healthStatus;
    private String missingOauthApplication;
    private String dbReplicationLagSeconds;
    private String lastEventId;
    private String lastEventTimestamp;
    private String lastSuccessfulStatusCheckTimestamp;
    private String cursorLastEventId;
    private String cursorLastEventTimestamp;
    private String version;
    private String revision;
    private String selectiveSyncType;
    private List<GitLabNamespaceBasic> namespaces;
    private Instant updatedAt;
    private List<GitLabStorageShardEntity> storageShards;
    private String storageShardsMatch;
    private GitLabGeoNodeStatusLinks links;

    private GitLabGeoNodeStatusOtherBuilder() {}

    public static GitLabGeoNodeStatusOtherBuilder builder() {
        return new GitLabGeoNodeStatusOtherBuilder();
    }

    public static GitLabGeoNodeStatusOtherBuilder builder(final GitLabGeoNodeStatusOther from) {
        return new GitLabGeoNodeStatusOtherBuilder()
                .geoNodeId(from.geoNodeId())
                .projectsCount(from.projectsCount())
                .gitFetchEventCountWeekly(from.gitFetchEventCountWeekly())
                .gitPushEventCountWeekly(from.gitPushEventCountWeekly())
                .proxyRemoteRequestsEventCountWeekly(from.proxyRemoteRequestsEventCountWeekly())
                .proxyLocalRequestsEventCountWeekly(from.proxyLocalRequestsEventCountWeekly())
                .repositoriesCheckedInPercentage(from.repositoriesCheckedInPercentage())
                .repositoriesCount(from.repositoriesCount())
                .repositoriesCheckedCount(from.repositoriesCheckedCount())
                .repositoriesCheckedFailedCount(from.repositoriesCheckedFailedCount())
                .replicationSlotsUsedInPercentage(from.replicationSlotsUsedInPercentage())
                .replicationSlotsCount(from.replicationSlotsCount())
                .replicationSlotsUsedCount(from.replicationSlotsUsedCount())
                .replicationSlotsMaxRetainedWalBytes(from.replicationSlotsMaxRetainedWalBytes())
                .healthy(from.healthy())
                .health(from.health())
                .healthStatus(from.healthStatus())
                .missingOauthApplication(from.missingOauthApplication())
                .dbReplicationLagSeconds(from.dbReplicationLagSeconds())
                .lastEventId(from.lastEventId())
                .lastEventTimestamp(from.lastEventTimestamp())
                .lastSuccessfulStatusCheckTimestamp(from.lastSuccessfulStatusCheckTimestamp())
                .cursorLastEventId(from.cursorLastEventId())
                .cursorLastEventTimestamp(from.cursorLastEventTimestamp())
                .version(from.version())
                .revision(from.revision())
                .selectiveSyncType(from.selectiveSyncType())
                .namespaces(from.namespaces())
                .updatedAt(from.updatedAt())
                .storageShards(from.storageShards())
                .storageShardsMatch(from.storageShardsMatch())
                .links(from.links());
    }

    public GitLabGeoNodeStatusOtherBuilder geoNodeId(final String geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder projectsCount(final String projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder gitFetchEventCountWeekly(final String gitFetchEventCountWeekly) {
        this.gitFetchEventCountWeekly = gitFetchEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder gitPushEventCountWeekly(final String gitPushEventCountWeekly) {
        this.gitPushEventCountWeekly = gitPushEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder proxyRemoteRequestsEventCountWeekly(final String proxyRemoteRequestsEventCountWeekly) {
        this.proxyRemoteRequestsEventCountWeekly = proxyRemoteRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder proxyLocalRequestsEventCountWeekly(final String proxyLocalRequestsEventCountWeekly) {
        this.proxyLocalRequestsEventCountWeekly = proxyLocalRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedInPercentage(final String repositoriesCheckedInPercentage) {
        this.repositoriesCheckedInPercentage = repositoriesCheckedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCount(final String repositoriesCount) {
        this.repositoriesCount = repositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedCount(final String repositoriesCheckedCount) {
        this.repositoriesCheckedCount = repositoriesCheckedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedFailedCount(final String repositoriesCheckedFailedCount) {
        this.repositoriesCheckedFailedCount = repositoriesCheckedFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsUsedInPercentage(final String replicationSlotsUsedInPercentage) {
        this.replicationSlotsUsedInPercentage = replicationSlotsUsedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsCount(final String replicationSlotsCount) {
        this.replicationSlotsCount = replicationSlotsCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsUsedCount(final String replicationSlotsUsedCount) {
        this.replicationSlotsUsedCount = replicationSlotsUsedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsMaxRetainedWalBytes(final String replicationSlotsMaxRetainedWalBytes) {
        this.replicationSlotsMaxRetainedWalBytes = replicationSlotsMaxRetainedWalBytes;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder healthy(final String healthy) {
        this.healthy = healthy;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder health(final String health) {
        this.health = health;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder missingOauthApplication(final String missingOauthApplication) {
        this.missingOauthApplication = missingOauthApplication;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder dbReplicationLagSeconds(final String dbReplicationLagSeconds) {
        this.dbReplicationLagSeconds = dbReplicationLagSeconds;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastEventId(final String lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastEventTimestamp(final String lastEventTimestamp) {
        this.lastEventTimestamp = lastEventTimestamp;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastSuccessfulStatusCheckTimestamp(final String lastSuccessfulStatusCheckTimestamp) {
        this.lastSuccessfulStatusCheckTimestamp = lastSuccessfulStatusCheckTimestamp;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder cursorLastEventId(final String cursorLastEventId) {
        this.cursorLastEventId = cursorLastEventId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder cursorLastEventTimestamp(final String cursorLastEventTimestamp) {
        this.cursorLastEventTimestamp = cursorLastEventTimestamp;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder namespaces(final List<GitLabNamespaceBasic> namespaces) {
        this.namespaces = namespaces;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder storageShards(final List<GitLabStorageShardEntity> storageShards) {
        this.storageShards = storageShards;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder storageShardsMatch(final String storageShardsMatch) {
        this.storageShardsMatch = storageShardsMatch;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder links(final GitLabGeoNodeStatusLinks links) {
        this.links = links;
        return this;
    }

    public GitLabGeoNodeStatusOther build() {
        return new GitLabGeoNodeStatusOther(geoNodeId, projectsCount, gitFetchEventCountWeekly, gitPushEventCountWeekly, proxyRemoteRequestsEventCountWeekly, proxyLocalRequestsEventCountWeekly, repositoriesCheckedInPercentage, repositoriesCount, repositoriesCheckedCount, repositoriesCheckedFailedCount, replicationSlotsUsedInPercentage, replicationSlotsCount, replicationSlotsUsedCount, replicationSlotsMaxRetainedWalBytes, healthy, health, healthStatus, missingOauthApplication, dbReplicationLagSeconds, lastEventId, lastEventTimestamp, lastSuccessfulStatusCheckTimestamp, cursorLastEventId, cursorLastEventTimestamp, version, revision, selectiveSyncType, namespaces, updatedAt, storageShards, storageShardsMatch, links);
    }
}

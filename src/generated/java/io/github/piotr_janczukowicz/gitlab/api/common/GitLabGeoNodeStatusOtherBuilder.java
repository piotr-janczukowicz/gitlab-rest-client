package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGeoNodeStatusOtherBuilder {

    private Long geoNodeId;
    private Integer projectsCount;
    private Integer gitFetchEventCountWeekly;
    private Integer gitPushEventCountWeekly;
    private Integer proxyRemoteRequestsEventCountWeekly;
    private Integer proxyLocalRequestsEventCountWeekly;
    private String repositoriesCheckedInPercentage;
    private Integer repositoriesCount;
    private Integer repositoriesCheckedCount;
    private Integer repositoriesCheckedFailedCount;
    private String replicationSlotsUsedInPercentage;
    private Integer replicationSlotsCount;
    private Integer replicationSlotsUsedCount;
    private Long replicationSlotsMaxRetainedWalBytes;
    private Boolean healthy;
    private String health;
    private String healthStatus;
    private Boolean missingOauthApplication;
    private Integer dbReplicationLagSeconds;
    private Long lastEventId;
    private Integer lastEventTimestamp;
    private Integer lastSuccessfulStatusCheckTimestamp;
    private Long cursorLastEventId;
    private Integer cursorLastEventTimestamp;
    private String version;
    private String revision;
    private String selectiveSyncType;
    private List<GitLabNamespaceBasic> namespaces;
    private Instant updatedAt;
    private List<GitLabStorageShardEntity> storageShards;
    private Boolean storageShardsMatch;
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

    public GitLabGeoNodeStatusOtherBuilder geoNodeId(final Long geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder projectsCount(final Integer projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder gitFetchEventCountWeekly(final Integer gitFetchEventCountWeekly) {
        this.gitFetchEventCountWeekly = gitFetchEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder gitPushEventCountWeekly(final Integer gitPushEventCountWeekly) {
        this.gitPushEventCountWeekly = gitPushEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder proxyRemoteRequestsEventCountWeekly(final Integer proxyRemoteRequestsEventCountWeekly) {
        this.proxyRemoteRequestsEventCountWeekly = proxyRemoteRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder proxyLocalRequestsEventCountWeekly(final Integer proxyLocalRequestsEventCountWeekly) {
        this.proxyLocalRequestsEventCountWeekly = proxyLocalRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedInPercentage(final String repositoriesCheckedInPercentage) {
        this.repositoriesCheckedInPercentage = repositoriesCheckedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCount(final Integer repositoriesCount) {
        this.repositoriesCount = repositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedCount(final Integer repositoriesCheckedCount) {
        this.repositoriesCheckedCount = repositoriesCheckedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder repositoriesCheckedFailedCount(final Integer repositoriesCheckedFailedCount) {
        this.repositoriesCheckedFailedCount = repositoriesCheckedFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsUsedInPercentage(final String replicationSlotsUsedInPercentage) {
        this.replicationSlotsUsedInPercentage = replicationSlotsUsedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsCount(final Integer replicationSlotsCount) {
        this.replicationSlotsCount = replicationSlotsCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsUsedCount(final Integer replicationSlotsUsedCount) {
        this.replicationSlotsUsedCount = replicationSlotsUsedCount;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder replicationSlotsMaxRetainedWalBytes(final Long replicationSlotsMaxRetainedWalBytes) {
        this.replicationSlotsMaxRetainedWalBytes = replicationSlotsMaxRetainedWalBytes;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder healthy(final Boolean healthy) {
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

    public GitLabGeoNodeStatusOtherBuilder missingOauthApplication(final Boolean missingOauthApplication) {
        this.missingOauthApplication = missingOauthApplication;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder dbReplicationLagSeconds(final Integer dbReplicationLagSeconds) {
        this.dbReplicationLagSeconds = dbReplicationLagSeconds;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastEventId(final Long lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastEventTimestamp(final Integer lastEventTimestamp) {
        this.lastEventTimestamp = lastEventTimestamp;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder lastSuccessfulStatusCheckTimestamp(final Integer lastSuccessfulStatusCheckTimestamp) {
        this.lastSuccessfulStatusCheckTimestamp = lastSuccessfulStatusCheckTimestamp;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder cursorLastEventId(final Long cursorLastEventId) {
        this.cursorLastEventId = cursorLastEventId;
        return this;
    }

    public GitLabGeoNodeStatusOtherBuilder cursorLastEventTimestamp(final Integer cursorLastEventTimestamp) {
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

    public GitLabGeoNodeStatusOtherBuilder storageShardsMatch(final Boolean storageShardsMatch) {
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

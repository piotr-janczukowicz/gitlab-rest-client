package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabStorageShardEntity;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGeoSiteStatusOtherBuilder {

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
    private GitLabGeoSiteStatusLinks links;
    private Boolean logicalReplicationEnabled;
    private Integer logicalReplicationSubscriptionsCount;
    private Integer logicalReplicationSubscriptionsDownCount;
    private Integer logicalReplicationSubscriptionsDisabledCount;
    private Integer logicalReplicationSubscriptionErrorsCount;
    private Integer logicalReplicationRelationsNotReadyCount;

    private GitLabGeoSiteStatusOtherBuilder() {}

    public static GitLabGeoSiteStatusOtherBuilder builder() {
        return new GitLabGeoSiteStatusOtherBuilder();
    }

    public static GitLabGeoSiteStatusOtherBuilder builder(final GitLabGeoSiteStatusOther from) {
        return new GitLabGeoSiteStatusOtherBuilder()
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
                .links(from.links())
                .logicalReplicationEnabled(from.logicalReplicationEnabled())
                .logicalReplicationSubscriptionsCount(from.logicalReplicationSubscriptionsCount())
                .logicalReplicationSubscriptionsDownCount(from.logicalReplicationSubscriptionsDownCount())
                .logicalReplicationSubscriptionsDisabledCount(from.logicalReplicationSubscriptionsDisabledCount())
                .logicalReplicationSubscriptionErrorsCount(from.logicalReplicationSubscriptionErrorsCount())
                .logicalReplicationRelationsNotReadyCount(from.logicalReplicationRelationsNotReadyCount());
    }

    public GitLabGeoSiteStatusOtherBuilder geoNodeId(final Long geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder projectsCount(final Integer projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder gitFetchEventCountWeekly(final Integer gitFetchEventCountWeekly) {
        this.gitFetchEventCountWeekly = gitFetchEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder gitPushEventCountWeekly(final Integer gitPushEventCountWeekly) {
        this.gitPushEventCountWeekly = gitPushEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder proxyRemoteRequestsEventCountWeekly(final Integer proxyRemoteRequestsEventCountWeekly) {
        this.proxyRemoteRequestsEventCountWeekly = proxyRemoteRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder proxyLocalRequestsEventCountWeekly(final Integer proxyLocalRequestsEventCountWeekly) {
        this.proxyLocalRequestsEventCountWeekly = proxyLocalRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedInPercentage(final String repositoriesCheckedInPercentage) {
        this.repositoriesCheckedInPercentage = repositoriesCheckedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCount(final Integer repositoriesCount) {
        this.repositoriesCount = repositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedCount(final Integer repositoriesCheckedCount) {
        this.repositoriesCheckedCount = repositoriesCheckedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedFailedCount(final Integer repositoriesCheckedFailedCount) {
        this.repositoriesCheckedFailedCount = repositoriesCheckedFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsUsedInPercentage(final String replicationSlotsUsedInPercentage) {
        this.replicationSlotsUsedInPercentage = replicationSlotsUsedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsCount(final Integer replicationSlotsCount) {
        this.replicationSlotsCount = replicationSlotsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsUsedCount(final Integer replicationSlotsUsedCount) {
        this.replicationSlotsUsedCount = replicationSlotsUsedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsMaxRetainedWalBytes(final Long replicationSlotsMaxRetainedWalBytes) {
        this.replicationSlotsMaxRetainedWalBytes = replicationSlotsMaxRetainedWalBytes;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder healthy(final Boolean healthy) {
        this.healthy = healthy;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder health(final String health) {
        this.health = health;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder missingOauthApplication(final Boolean missingOauthApplication) {
        this.missingOauthApplication = missingOauthApplication;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder dbReplicationLagSeconds(final Integer dbReplicationLagSeconds) {
        this.dbReplicationLagSeconds = dbReplicationLagSeconds;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastEventId(final Long lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastEventTimestamp(final Integer lastEventTimestamp) {
        this.lastEventTimestamp = lastEventTimestamp;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastSuccessfulStatusCheckTimestamp(final Integer lastSuccessfulStatusCheckTimestamp) {
        this.lastSuccessfulStatusCheckTimestamp = lastSuccessfulStatusCheckTimestamp;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder cursorLastEventId(final Long cursorLastEventId) {
        this.cursorLastEventId = cursorLastEventId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder cursorLastEventTimestamp(final Integer cursorLastEventTimestamp) {
        this.cursorLastEventTimestamp = cursorLastEventTimestamp;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder namespaces(final List<GitLabNamespaceBasic> namespaces) {
        this.namespaces = namespaces;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder storageShards(final List<GitLabStorageShardEntity> storageShards) {
        this.storageShards = storageShards;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder storageShardsMatch(final Boolean storageShardsMatch) {
        this.storageShardsMatch = storageShardsMatch;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder links(final GitLabGeoSiteStatusLinks links) {
        this.links = links;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationEnabled(final Boolean logicalReplicationEnabled) {
        this.logicalReplicationEnabled = logicalReplicationEnabled;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationSubscriptionsCount(final Integer logicalReplicationSubscriptionsCount) {
        this.logicalReplicationSubscriptionsCount = logicalReplicationSubscriptionsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationSubscriptionsDownCount(final Integer logicalReplicationSubscriptionsDownCount) {
        this.logicalReplicationSubscriptionsDownCount = logicalReplicationSubscriptionsDownCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationSubscriptionsDisabledCount(final Integer logicalReplicationSubscriptionsDisabledCount) {
        this.logicalReplicationSubscriptionsDisabledCount = logicalReplicationSubscriptionsDisabledCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationSubscriptionErrorsCount(final Integer logicalReplicationSubscriptionErrorsCount) {
        this.logicalReplicationSubscriptionErrorsCount = logicalReplicationSubscriptionErrorsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder logicalReplicationRelationsNotReadyCount(final Integer logicalReplicationRelationsNotReadyCount) {
        this.logicalReplicationRelationsNotReadyCount = logicalReplicationRelationsNotReadyCount;
        return this;
    }

    public GitLabGeoSiteStatusOther build() {
        return new GitLabGeoSiteStatusOther(geoNodeId, projectsCount, gitFetchEventCountWeekly, gitPushEventCountWeekly, proxyRemoteRequestsEventCountWeekly, proxyLocalRequestsEventCountWeekly, repositoriesCheckedInPercentage, repositoriesCount, repositoriesCheckedCount, repositoriesCheckedFailedCount, replicationSlotsUsedInPercentage, replicationSlotsCount, replicationSlotsUsedCount, replicationSlotsMaxRetainedWalBytes, healthy, health, healthStatus, missingOauthApplication, dbReplicationLagSeconds, lastEventId, lastEventTimestamp, lastSuccessfulStatusCheckTimestamp, cursorLastEventId, cursorLastEventTimestamp, version, revision, selectiveSyncType, namespaces, updatedAt, storageShards, storageShardsMatch, links, logicalReplicationEnabled, logicalReplicationSubscriptionsCount, logicalReplicationSubscriptionsDownCount, logicalReplicationSubscriptionsDisabledCount, logicalReplicationSubscriptionErrorsCount, logicalReplicationRelationsNotReadyCount);
    }
}

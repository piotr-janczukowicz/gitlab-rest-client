package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabStorageShardEntity;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGeoSiteStatusOtherBuilder {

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
    private GitLabGeoSiteStatusLinks links;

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
                .links(from.links());
    }

    public GitLabGeoSiteStatusOtherBuilder geoNodeId(final String geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder projectsCount(final String projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder gitFetchEventCountWeekly(final String gitFetchEventCountWeekly) {
        this.gitFetchEventCountWeekly = gitFetchEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder gitPushEventCountWeekly(final String gitPushEventCountWeekly) {
        this.gitPushEventCountWeekly = gitPushEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder proxyRemoteRequestsEventCountWeekly(final String proxyRemoteRequestsEventCountWeekly) {
        this.proxyRemoteRequestsEventCountWeekly = proxyRemoteRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder proxyLocalRequestsEventCountWeekly(final String proxyLocalRequestsEventCountWeekly) {
        this.proxyLocalRequestsEventCountWeekly = proxyLocalRequestsEventCountWeekly;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedInPercentage(final String repositoriesCheckedInPercentage) {
        this.repositoriesCheckedInPercentage = repositoriesCheckedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCount(final String repositoriesCount) {
        this.repositoriesCount = repositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedCount(final String repositoriesCheckedCount) {
        this.repositoriesCheckedCount = repositoriesCheckedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder repositoriesCheckedFailedCount(final String repositoriesCheckedFailedCount) {
        this.repositoriesCheckedFailedCount = repositoriesCheckedFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsUsedInPercentage(final String replicationSlotsUsedInPercentage) {
        this.replicationSlotsUsedInPercentage = replicationSlotsUsedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsCount(final String replicationSlotsCount) {
        this.replicationSlotsCount = replicationSlotsCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsUsedCount(final String replicationSlotsUsedCount) {
        this.replicationSlotsUsedCount = replicationSlotsUsedCount;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder replicationSlotsMaxRetainedWalBytes(final String replicationSlotsMaxRetainedWalBytes) {
        this.replicationSlotsMaxRetainedWalBytes = replicationSlotsMaxRetainedWalBytes;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder healthy(final String healthy) {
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

    public GitLabGeoSiteStatusOtherBuilder missingOauthApplication(final String missingOauthApplication) {
        this.missingOauthApplication = missingOauthApplication;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder dbReplicationLagSeconds(final String dbReplicationLagSeconds) {
        this.dbReplicationLagSeconds = dbReplicationLagSeconds;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastEventId(final String lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastEventTimestamp(final String lastEventTimestamp) {
        this.lastEventTimestamp = lastEventTimestamp;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder lastSuccessfulStatusCheckTimestamp(final String lastSuccessfulStatusCheckTimestamp) {
        this.lastSuccessfulStatusCheckTimestamp = lastSuccessfulStatusCheckTimestamp;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder cursorLastEventId(final String cursorLastEventId) {
        this.cursorLastEventId = cursorLastEventId;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder cursorLastEventTimestamp(final String cursorLastEventTimestamp) {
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

    public GitLabGeoSiteStatusOtherBuilder storageShardsMatch(final String storageShardsMatch) {
        this.storageShardsMatch = storageShardsMatch;
        return this;
    }

    public GitLabGeoSiteStatusOtherBuilder links(final GitLabGeoSiteStatusLinks links) {
        this.links = links;
        return this;
    }

    public GitLabGeoSiteStatusOther build() {
        return new GitLabGeoSiteStatusOther(geoNodeId, projectsCount, gitFetchEventCountWeekly, gitPushEventCountWeekly, proxyRemoteRequestsEventCountWeekly, proxyLocalRequestsEventCountWeekly, repositoriesCheckedInPercentage, repositoriesCount, repositoriesCheckedCount, repositoriesCheckedFailedCount, replicationSlotsUsedInPercentage, replicationSlotsCount, replicationSlotsUsedCount, replicationSlotsMaxRetainedWalBytes, healthy, health, healthStatus, missingOauthApplication, dbReplicationLagSeconds, lastEventId, lastEventTimestamp, lastSuccessfulStatusCheckTimestamp, cursorLastEventId, cursorLastEventTimestamp, version, revision, selectiveSyncType, namespaces, updatedAt, storageShards, storageShardsMatch, links);
    }
}

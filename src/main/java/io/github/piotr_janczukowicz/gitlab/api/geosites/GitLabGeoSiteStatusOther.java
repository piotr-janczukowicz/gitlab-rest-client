package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabStorageShardEntity;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSiteStatusOther(
        @Nullable Long geoNodeId,
        @Nullable Integer projectsCount,
        @Nullable Integer gitFetchEventCountWeekly,
        @Nullable Integer gitPushEventCountWeekly,
        @Nullable Integer proxyRemoteRequestsEventCountWeekly,
        @Nullable Integer proxyLocalRequestsEventCountWeekly,
        @Nullable String repositoriesCheckedInPercentage,
        @Nullable Integer repositoriesCount,
        @Nullable Integer repositoriesCheckedCount,
        @Nullable Integer repositoriesCheckedFailedCount,
        @Nullable String replicationSlotsUsedInPercentage,
        @Nullable Integer replicationSlotsCount,
        @Nullable Integer replicationSlotsUsedCount,
        @Nullable Long replicationSlotsMaxRetainedWalBytes,
        @Nullable Boolean healthy,
        @Nullable String health,
        @Nullable String healthStatus,
        @Nullable Boolean missingOauthApplication,
        @Nullable Integer dbReplicationLagSeconds,
        @Nullable Long lastEventId,
        @Nullable Integer lastEventTimestamp,
        @Nullable Integer lastSuccessfulStatusCheckTimestamp,
        @Nullable Long cursorLastEventId,
        @Nullable Integer cursorLastEventTimestamp,
        @Nullable String version,
        @Nullable String revision,
        @Nullable String selectiveSyncType,
        @Deprecated @Nullable List<GitLabNamespaceBasic> namespaces,

        @Nullable Instant updatedAt,
        @Nullable List<GitLabStorageShardEntity> storageShards,
        @Nullable Boolean storageShardsMatch,
        @JsonProperty("_links") @Nullable GitLabGeoSiteStatusLinks links,
        @Nullable Boolean logicalReplicationEnabled,
        @Nullable Integer logicalReplicationSubscriptionsCount,
        @Nullable Integer logicalReplicationSubscriptionsDownCount,
        @Nullable Integer logicalReplicationSubscriptionsDisabledCount,
        @Nullable Integer logicalReplicationSubscriptionErrorsCount,
        @Nullable Integer logicalReplicationRelationsNotReadyCount) {}

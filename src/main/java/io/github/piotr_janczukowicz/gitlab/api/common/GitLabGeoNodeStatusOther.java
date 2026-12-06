package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeStatusOther(
        @Nullable String geoNodeId,
        @Nullable String projectsCount,
        @Nullable String gitFetchEventCountWeekly,
        @Nullable String gitPushEventCountWeekly,
        @Nullable String proxyRemoteRequestsEventCountWeekly,
        @Nullable String proxyLocalRequestsEventCountWeekly,
        @Nullable String repositoriesCheckedInPercentage,
        @Nullable String repositoriesCount,
        @Nullable String repositoriesCheckedCount,
        @Nullable String repositoriesCheckedFailedCount,
        @Nullable String replicationSlotsUsedInPercentage,
        @Nullable String replicationSlotsCount,
        @Nullable String replicationSlotsUsedCount,
        @Nullable String replicationSlotsMaxRetainedWalBytes,
        @Nullable String healthy,
        @Nullable String health,
        @Nullable String healthStatus,
        @Nullable String missingOauthApplication,
        @Nullable String dbReplicationLagSeconds,
        @Nullable String lastEventId,
        @Nullable String lastEventTimestamp,
        @Nullable String lastSuccessfulStatusCheckTimestamp,
        @Nullable String cursorLastEventId,
        @Nullable String cursorLastEventTimestamp,
        @Nullable String version,
        @Nullable String revision,
        @Nullable String selectiveSyncType,
        @Nullable List<GitLabNamespaceBasic> namespaces,

        @Nullable Instant updatedAt,
        @Nullable List<GitLabStorageShardEntity> storageShards,
        @Nullable String storageShardsMatch,
        @JsonProperty("_links") @Nullable GitLabGeoNodeStatusLinks links) {}

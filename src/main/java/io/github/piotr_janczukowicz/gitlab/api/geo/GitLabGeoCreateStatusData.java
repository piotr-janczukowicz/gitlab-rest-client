package io.github.piotr_janczukowicz.gitlab.api.geo;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoCreateStatusData(
        long geoNodeId,
        @Nullable Integer dbReplicationLagSeconds,
        @Nullable Long lastEventId,
        @Nullable Instant lastEventDate,
        @Nullable Long cursorLastEventId,
        @Nullable Instant cursorLastEventDate,
        @Nullable Instant lastSuccessfulStatusCheckAt,
        @Nullable String statusMessage,
        @Nullable Integer replicationSlotsCount,
        @Nullable Integer replicationSlotsUsedCount,
        @Nullable Long replicationSlotsMaxRetainedWalBytes,
        @Nullable String version,
        @Nullable String revision,
        @Nullable GitLabGeoCreateStatusDataStatus status) {}

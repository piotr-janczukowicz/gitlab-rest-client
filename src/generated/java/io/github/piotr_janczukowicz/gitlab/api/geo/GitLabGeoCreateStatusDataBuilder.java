package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGeoCreateStatusDataBuilder {

    private long geoNodeId;
    private Integer dbReplicationLagSeconds;
    private Long lastEventId;
    private Instant lastEventDate;
    private Long cursorLastEventId;
    private Instant cursorLastEventDate;
    private Instant lastSuccessfulStatusCheckAt;
    private String statusMessage;
    private Integer replicationSlotsCount;
    private Integer replicationSlotsUsedCount;
    private Long replicationSlotsMaxRetainedWalBytes;
    private String version;
    private String revision;
    private GitLabGeoCreateStatusDataStatus status;

    private GitLabGeoCreateStatusDataBuilder() {}

    public static GitLabGeoCreateStatusDataBuilder builder() {
        return new GitLabGeoCreateStatusDataBuilder();
    }

    public static GitLabGeoCreateStatusDataBuilder builder(final GitLabGeoCreateStatusData from) {
        return new GitLabGeoCreateStatusDataBuilder()
                .geoNodeId(from.geoNodeId())
                .dbReplicationLagSeconds(from.dbReplicationLagSeconds())
                .lastEventId(from.lastEventId())
                .lastEventDate(from.lastEventDate())
                .cursorLastEventId(from.cursorLastEventId())
                .cursorLastEventDate(from.cursorLastEventDate())
                .lastSuccessfulStatusCheckAt(from.lastSuccessfulStatusCheckAt())
                .statusMessage(from.statusMessage())
                .replicationSlotsCount(from.replicationSlotsCount())
                .replicationSlotsUsedCount(from.replicationSlotsUsedCount())
                .replicationSlotsMaxRetainedWalBytes(from.replicationSlotsMaxRetainedWalBytes())
                .version(from.version())
                .revision(from.revision())
                .status(from.status());
    }

    public GitLabGeoCreateStatusDataBuilder geoNodeId(final long geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder dbReplicationLagSeconds(final Integer dbReplicationLagSeconds) {
        this.dbReplicationLagSeconds = dbReplicationLagSeconds;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder lastEventId(final Long lastEventId) {
        this.lastEventId = lastEventId;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder lastEventDate(final Instant lastEventDate) {
        this.lastEventDate = lastEventDate;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder cursorLastEventId(final Long cursorLastEventId) {
        this.cursorLastEventId = cursorLastEventId;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder cursorLastEventDate(final Instant cursorLastEventDate) {
        this.cursorLastEventDate = cursorLastEventDate;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder lastSuccessfulStatusCheckAt(final Instant lastSuccessfulStatusCheckAt) {
        this.lastSuccessfulStatusCheckAt = lastSuccessfulStatusCheckAt;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder statusMessage(final String statusMessage) {
        this.statusMessage = statusMessage;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder replicationSlotsCount(final Integer replicationSlotsCount) {
        this.replicationSlotsCount = replicationSlotsCount;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder replicationSlotsUsedCount(final Integer replicationSlotsUsedCount) {
        this.replicationSlotsUsedCount = replicationSlotsUsedCount;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder replicationSlotsMaxRetainedWalBytes(final Long replicationSlotsMaxRetainedWalBytes) {
        this.replicationSlotsMaxRetainedWalBytes = replicationSlotsMaxRetainedWalBytes;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabGeoCreateStatusDataBuilder status(final GitLabGeoCreateStatusDataStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGeoCreateStatusData build() {
        return new GitLabGeoCreateStatusData(geoNodeId, dbReplicationLagSeconds, lastEventId, lastEventDate, cursorLastEventId, cursorLastEventDate, lastSuccessfulStatusCheckAt, statusMessage, replicationSlotsCount, replicationSlotsUsedCount, replicationSlotsMaxRetainedWalBytes, version, revision, status);
    }
}

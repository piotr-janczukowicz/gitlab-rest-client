package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodesCreatePayloadBuilder {

    private Boolean primary;
    private Boolean enabled;
    private String name;
    private String url;
    private String internalUrl;
    private Integer filesMaxCapacity;
    private Integer reposMaxCapacity;
    private Integer verificationMaxCapacity;
    private Integer containerRepositoriesMaxCapacity;
    private Boolean syncObjectStorage;
    private String selectiveSyncType;
    private List<String> selectiveSyncShards;
    private List<Long> selectiveSyncNamespaceIds;
    private List<Long> selectiveSyncOrganizationIds;
    private Integer minimumReverificationInterval;
    private Integer checksumMismatchReportThreshold;
    private Integer checksumMismatchSelfHealCooldownMinutes;

    private GitLabGeoNodesCreatePayloadBuilder() {}

    public static GitLabGeoNodesCreatePayloadBuilder builder() {
        return new GitLabGeoNodesCreatePayloadBuilder();
    }

    public static GitLabGeoNodesCreatePayloadBuilder builder(final GitLabGeoNodesCreatePayload from) {
        return new GitLabGeoNodesCreatePayloadBuilder()
                .primary(from.primary())
                .enabled(from.enabled())
                .name(from.name())
                .url(from.url())
                .internalUrl(from.internalUrl())
                .filesMaxCapacity(from.filesMaxCapacity())
                .reposMaxCapacity(from.reposMaxCapacity())
                .verificationMaxCapacity(from.verificationMaxCapacity())
                .containerRepositoriesMaxCapacity(from.containerRepositoriesMaxCapacity())
                .syncObjectStorage(from.syncObjectStorage())
                .selectiveSyncType(from.selectiveSyncType())
                .selectiveSyncShards(from.selectiveSyncShards())
                .selectiveSyncNamespaceIds(from.selectiveSyncNamespaceIds())
                .selectiveSyncOrganizationIds(from.selectiveSyncOrganizationIds())
                .minimumReverificationInterval(from.minimumReverificationInterval())
                .checksumMismatchReportThreshold(from.checksumMismatchReportThreshold())
                .checksumMismatchSelfHealCooldownMinutes(from.checksumMismatchSelfHealCooldownMinutes());
    }

    public GitLabGeoNodesCreatePayloadBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder internalUrl(final String internalUrl) {
        this.internalUrl = internalUrl;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder filesMaxCapacity(final Integer filesMaxCapacity) {
        this.filesMaxCapacity = filesMaxCapacity;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder reposMaxCapacity(final Integer reposMaxCapacity) {
        this.reposMaxCapacity = reposMaxCapacity;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder verificationMaxCapacity(final Integer verificationMaxCapacity) {
        this.verificationMaxCapacity = verificationMaxCapacity;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder containerRepositoriesMaxCapacity(final Integer containerRepositoriesMaxCapacity) {
        this.containerRepositoriesMaxCapacity = containerRepositoriesMaxCapacity;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder syncObjectStorage(final Boolean syncObjectStorage) {
        this.syncObjectStorage = syncObjectStorage;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder selectiveSyncShards(final List<String> selectiveSyncShards) {
        this.selectiveSyncShards = selectiveSyncShards;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder selectiveSyncNamespaceIds(final List<Long> selectiveSyncNamespaceIds) {
        this.selectiveSyncNamespaceIds = selectiveSyncNamespaceIds;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder selectiveSyncOrganizationIds(final List<Long> selectiveSyncOrganizationIds) {
        this.selectiveSyncOrganizationIds = selectiveSyncOrganizationIds;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder minimumReverificationInterval(final Integer minimumReverificationInterval) {
        this.minimumReverificationInterval = minimumReverificationInterval;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder checksumMismatchReportThreshold(final Integer checksumMismatchReportThreshold) {
        this.checksumMismatchReportThreshold = checksumMismatchReportThreshold;
        return this;
    }

    public GitLabGeoNodesCreatePayloadBuilder checksumMismatchSelfHealCooldownMinutes(final Integer checksumMismatchSelfHealCooldownMinutes) {
        this.checksumMismatchSelfHealCooldownMinutes = checksumMismatchSelfHealCooldownMinutes;
        return this;
    }

    public GitLabGeoNodesCreatePayload build() {
        return new GitLabGeoNodesCreatePayload(primary, enabled, name, url, internalUrl, filesMaxCapacity, reposMaxCapacity, verificationMaxCapacity, containerRepositoriesMaxCapacity, syncObjectStorage, selectiveSyncType, selectiveSyncShards, selectiveSyncNamespaceIds, selectiveSyncOrganizationIds, minimumReverificationInterval, checksumMismatchReportThreshold, checksumMismatchSelfHealCooldownMinutes);
    }
}

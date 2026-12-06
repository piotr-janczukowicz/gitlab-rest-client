package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoSitesCreatePayloadBuilder {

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
    private Integer blobDownloadTimeout;

    private GitLabGeoSitesCreatePayloadBuilder() {}

    public static GitLabGeoSitesCreatePayloadBuilder builder() {
        return new GitLabGeoSitesCreatePayloadBuilder();
    }

    public static GitLabGeoSitesCreatePayloadBuilder builder(final GitLabGeoSitesCreatePayload from) {
        return new GitLabGeoSitesCreatePayloadBuilder()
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
                .checksumMismatchSelfHealCooldownMinutes(from.checksumMismatchSelfHealCooldownMinutes())
                .blobDownloadTimeout(from.blobDownloadTimeout());
    }

    public GitLabGeoSitesCreatePayloadBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder internalUrl(final String internalUrl) {
        this.internalUrl = internalUrl;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder filesMaxCapacity(final Integer filesMaxCapacity) {
        this.filesMaxCapacity = filesMaxCapacity;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder reposMaxCapacity(final Integer reposMaxCapacity) {
        this.reposMaxCapacity = reposMaxCapacity;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder verificationMaxCapacity(final Integer verificationMaxCapacity) {
        this.verificationMaxCapacity = verificationMaxCapacity;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder containerRepositoriesMaxCapacity(final Integer containerRepositoriesMaxCapacity) {
        this.containerRepositoriesMaxCapacity = containerRepositoriesMaxCapacity;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder syncObjectStorage(final Boolean syncObjectStorage) {
        this.syncObjectStorage = syncObjectStorage;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder selectiveSyncShards(final List<String> selectiveSyncShards) {
        this.selectiveSyncShards = selectiveSyncShards;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder selectiveSyncNamespaceIds(final List<Long> selectiveSyncNamespaceIds) {
        this.selectiveSyncNamespaceIds = selectiveSyncNamespaceIds;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder selectiveSyncOrganizationIds(final List<Long> selectiveSyncOrganizationIds) {
        this.selectiveSyncOrganizationIds = selectiveSyncOrganizationIds;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder minimumReverificationInterval(final Integer minimumReverificationInterval) {
        this.minimumReverificationInterval = minimumReverificationInterval;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder checksumMismatchReportThreshold(final Integer checksumMismatchReportThreshold) {
        this.checksumMismatchReportThreshold = checksumMismatchReportThreshold;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder checksumMismatchSelfHealCooldownMinutes(final Integer checksumMismatchSelfHealCooldownMinutes) {
        this.checksumMismatchSelfHealCooldownMinutes = checksumMismatchSelfHealCooldownMinutes;
        return this;
    }

    public GitLabGeoSitesCreatePayloadBuilder blobDownloadTimeout(final Integer blobDownloadTimeout) {
        this.blobDownloadTimeout = blobDownloadTimeout;
        return this;
    }

    public GitLabGeoSitesCreatePayload build() {
        return new GitLabGeoSitesCreatePayload(primary, enabled, name, url, internalUrl, filesMaxCapacity, reposMaxCapacity, verificationMaxCapacity, containerRepositoriesMaxCapacity, syncObjectStorage, selectiveSyncType, selectiveSyncShards, selectiveSyncNamespaceIds, selectiveSyncOrganizationIds, minimumReverificationInterval, checksumMismatchReportThreshold, checksumMismatchSelfHealCooldownMinutes, blobDownloadTimeout);
    }
}

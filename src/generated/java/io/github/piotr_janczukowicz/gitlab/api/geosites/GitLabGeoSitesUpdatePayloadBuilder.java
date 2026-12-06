package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoSitesUpdatePayloadBuilder {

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

    private GitLabGeoSitesUpdatePayloadBuilder() {}

    public static GitLabGeoSitesUpdatePayloadBuilder builder() {
        return new GitLabGeoSitesUpdatePayloadBuilder();
    }

    public static GitLabGeoSitesUpdatePayloadBuilder builder(final GitLabGeoSitesUpdatePayload from) {
        return new GitLabGeoSitesUpdatePayloadBuilder()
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

    public GitLabGeoSitesUpdatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder internalUrl(final String internalUrl) {
        this.internalUrl = internalUrl;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder filesMaxCapacity(final Integer filesMaxCapacity) {
        this.filesMaxCapacity = filesMaxCapacity;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder reposMaxCapacity(final Integer reposMaxCapacity) {
        this.reposMaxCapacity = reposMaxCapacity;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder verificationMaxCapacity(final Integer verificationMaxCapacity) {
        this.verificationMaxCapacity = verificationMaxCapacity;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder containerRepositoriesMaxCapacity(final Integer containerRepositoriesMaxCapacity) {
        this.containerRepositoriesMaxCapacity = containerRepositoriesMaxCapacity;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder syncObjectStorage(final Boolean syncObjectStorage) {
        this.syncObjectStorage = syncObjectStorage;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder selectiveSyncShards(final List<String> selectiveSyncShards) {
        this.selectiveSyncShards = selectiveSyncShards;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder selectiveSyncNamespaceIds(final List<Long> selectiveSyncNamespaceIds) {
        this.selectiveSyncNamespaceIds = selectiveSyncNamespaceIds;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder selectiveSyncOrganizationIds(final List<Long> selectiveSyncOrganizationIds) {
        this.selectiveSyncOrganizationIds = selectiveSyncOrganizationIds;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder minimumReverificationInterval(final Integer minimumReverificationInterval) {
        this.minimumReverificationInterval = minimumReverificationInterval;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder checksumMismatchReportThreshold(final Integer checksumMismatchReportThreshold) {
        this.checksumMismatchReportThreshold = checksumMismatchReportThreshold;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder checksumMismatchSelfHealCooldownMinutes(final Integer checksumMismatchSelfHealCooldownMinutes) {
        this.checksumMismatchSelfHealCooldownMinutes = checksumMismatchSelfHealCooldownMinutes;
        return this;
    }

    public GitLabGeoSitesUpdatePayloadBuilder blobDownloadTimeout(final Integer blobDownloadTimeout) {
        this.blobDownloadTimeout = blobDownloadTimeout;
        return this;
    }

    public GitLabGeoSitesUpdatePayload build() {
        return new GitLabGeoSitesUpdatePayload(enabled, name, url, internalUrl, filesMaxCapacity, reposMaxCapacity, verificationMaxCapacity, containerRepositoriesMaxCapacity, syncObjectStorage, selectiveSyncType, selectiveSyncShards, selectiveSyncNamespaceIds, selectiveSyncOrganizationIds, minimumReverificationInterval, checksumMismatchReportThreshold, checksumMismatchSelfHealCooldownMinutes, blobDownloadTimeout);
    }
}

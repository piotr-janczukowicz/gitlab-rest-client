package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoSiteBuilder {

    private Long id;
    private String name;
    private String url;
    private String internalUrl;
    private Boolean primary;
    private Boolean enabled;
    private Boolean current;
    private Integer filesMaxCapacity;
    private Integer reposMaxCapacity;
    private Integer verificationMaxCapacity;
    private Integer containerRepositoriesMaxCapacity;
    private String selectiveSyncType;
    private List<String> selectiveSyncShards;
    private List<Long> selectiveSyncNamespaceIds;
    private List<Long> selectiveSyncOrganizationIds;
    private Integer minimumReverificationInterval;
    private Integer blobDownloadTimeout;
    private Integer checksumMismatchReportThreshold;
    private Integer checksumMismatchSelfHealCooldownMinutes;
    private Boolean syncObjectStorage;
    private String webEditUrl;
    private String webGeoReplicationDetailsUrl;
    private GitLabGeoSiteLinks links;

    private GitLabGeoSiteBuilder() {}

    public static GitLabGeoSiteBuilder builder() {
        return new GitLabGeoSiteBuilder();
    }

    public static GitLabGeoSiteBuilder builder(final GitLabGeoSite from) {
        return new GitLabGeoSiteBuilder()
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .internalUrl(from.internalUrl())
                .primary(from.primary())
                .enabled(from.enabled())
                .current(from.current())
                .filesMaxCapacity(from.filesMaxCapacity())
                .reposMaxCapacity(from.reposMaxCapacity())
                .verificationMaxCapacity(from.verificationMaxCapacity())
                .containerRepositoriesMaxCapacity(from.containerRepositoriesMaxCapacity())
                .selectiveSyncType(from.selectiveSyncType())
                .selectiveSyncShards(from.selectiveSyncShards())
                .selectiveSyncNamespaceIds(from.selectiveSyncNamespaceIds())
                .selectiveSyncOrganizationIds(from.selectiveSyncOrganizationIds())
                .minimumReverificationInterval(from.minimumReverificationInterval())
                .blobDownloadTimeout(from.blobDownloadTimeout())
                .checksumMismatchReportThreshold(from.checksumMismatchReportThreshold())
                .checksumMismatchSelfHealCooldownMinutes(from.checksumMismatchSelfHealCooldownMinutes())
                .syncObjectStorage(from.syncObjectStorage())
                .webEditUrl(from.webEditUrl())
                .webGeoReplicationDetailsUrl(from.webGeoReplicationDetailsUrl())
                .links(from.links());
    }

    public GitLabGeoSiteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGeoSiteBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGeoSiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGeoSiteBuilder internalUrl(final String internalUrl) {
        this.internalUrl = internalUrl;
        return this;
    }

    public GitLabGeoSiteBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitLabGeoSiteBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGeoSiteBuilder current(final Boolean current) {
        this.current = current;
        return this;
    }

    public GitLabGeoSiteBuilder filesMaxCapacity(final Integer filesMaxCapacity) {
        this.filesMaxCapacity = filesMaxCapacity;
        return this;
    }

    public GitLabGeoSiteBuilder reposMaxCapacity(final Integer reposMaxCapacity) {
        this.reposMaxCapacity = reposMaxCapacity;
        return this;
    }

    public GitLabGeoSiteBuilder verificationMaxCapacity(final Integer verificationMaxCapacity) {
        this.verificationMaxCapacity = verificationMaxCapacity;
        return this;
    }

    public GitLabGeoSiteBuilder containerRepositoriesMaxCapacity(final Integer containerRepositoriesMaxCapacity) {
        this.containerRepositoriesMaxCapacity = containerRepositoriesMaxCapacity;
        return this;
    }

    public GitLabGeoSiteBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoSiteBuilder selectiveSyncShards(final List<String> selectiveSyncShards) {
        this.selectiveSyncShards = selectiveSyncShards;
        return this;
    }

    public GitLabGeoSiteBuilder selectiveSyncNamespaceIds(final List<Long> selectiveSyncNamespaceIds) {
        this.selectiveSyncNamespaceIds = selectiveSyncNamespaceIds;
        return this;
    }

    public GitLabGeoSiteBuilder selectiveSyncOrganizationIds(final List<Long> selectiveSyncOrganizationIds) {
        this.selectiveSyncOrganizationIds = selectiveSyncOrganizationIds;
        return this;
    }

    public GitLabGeoSiteBuilder minimumReverificationInterval(final Integer minimumReverificationInterval) {
        this.minimumReverificationInterval = minimumReverificationInterval;
        return this;
    }

    public GitLabGeoSiteBuilder blobDownloadTimeout(final Integer blobDownloadTimeout) {
        this.blobDownloadTimeout = blobDownloadTimeout;
        return this;
    }

    public GitLabGeoSiteBuilder checksumMismatchReportThreshold(final Integer checksumMismatchReportThreshold) {
        this.checksumMismatchReportThreshold = checksumMismatchReportThreshold;
        return this;
    }

    public GitLabGeoSiteBuilder checksumMismatchSelfHealCooldownMinutes(final Integer checksumMismatchSelfHealCooldownMinutes) {
        this.checksumMismatchSelfHealCooldownMinutes = checksumMismatchSelfHealCooldownMinutes;
        return this;
    }

    public GitLabGeoSiteBuilder syncObjectStorage(final Boolean syncObjectStorage) {
        this.syncObjectStorage = syncObjectStorage;
        return this;
    }

    public GitLabGeoSiteBuilder webEditUrl(final String webEditUrl) {
        this.webEditUrl = webEditUrl;
        return this;
    }

    public GitLabGeoSiteBuilder webGeoReplicationDetailsUrl(final String webGeoReplicationDetailsUrl) {
        this.webGeoReplicationDetailsUrl = webGeoReplicationDetailsUrl;
        return this;
    }

    public GitLabGeoSiteBuilder links(final GitLabGeoSiteLinks links) {
        this.links = links;
        return this;
    }

    public GitLabGeoSite build() {
        return new GitLabGeoSite(id, name, url, internalUrl, primary, enabled, current, filesMaxCapacity, reposMaxCapacity, verificationMaxCapacity, containerRepositoriesMaxCapacity, selectiveSyncType, selectiveSyncShards, selectiveSyncNamespaceIds, selectiveSyncOrganizationIds, minimumReverificationInterval, blobDownloadTimeout, checksumMismatchReportThreshold, checksumMismatchSelfHealCooldownMinutes, syncObjectStorage, webEditUrl, webGeoReplicationDetailsUrl, links);
    }
}

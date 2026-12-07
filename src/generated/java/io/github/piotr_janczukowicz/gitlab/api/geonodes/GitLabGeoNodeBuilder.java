package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeBuilder {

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
    private String cloneProtocol;
    private String webEditUrl;
    private String webGeoReplicationDetailsUrl;
    private GitLabGeoNodeLinks links;

    private GitLabGeoNodeBuilder() {}

    public static GitLabGeoNodeBuilder builder() {
        return new GitLabGeoNodeBuilder();
    }

    public static GitLabGeoNodeBuilder builder(final GitLabGeoNode from) {
        return new GitLabGeoNodeBuilder()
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
                .cloneProtocol(from.cloneProtocol())
                .webEditUrl(from.webEditUrl())
                .webGeoReplicationDetailsUrl(from.webGeoReplicationDetailsUrl())
                .links(from.links());
    }

    public GitLabGeoNodeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGeoNodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGeoNodeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGeoNodeBuilder internalUrl(final String internalUrl) {
        this.internalUrl = internalUrl;
        return this;
    }

    public GitLabGeoNodeBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitLabGeoNodeBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGeoNodeBuilder current(final Boolean current) {
        this.current = current;
        return this;
    }

    public GitLabGeoNodeBuilder filesMaxCapacity(final Integer filesMaxCapacity) {
        this.filesMaxCapacity = filesMaxCapacity;
        return this;
    }

    public GitLabGeoNodeBuilder reposMaxCapacity(final Integer reposMaxCapacity) {
        this.reposMaxCapacity = reposMaxCapacity;
        return this;
    }

    public GitLabGeoNodeBuilder verificationMaxCapacity(final Integer verificationMaxCapacity) {
        this.verificationMaxCapacity = verificationMaxCapacity;
        return this;
    }

    public GitLabGeoNodeBuilder containerRepositoriesMaxCapacity(final Integer containerRepositoriesMaxCapacity) {
        this.containerRepositoriesMaxCapacity = containerRepositoriesMaxCapacity;
        return this;
    }

    public GitLabGeoNodeBuilder selectiveSyncType(final String selectiveSyncType) {
        this.selectiveSyncType = selectiveSyncType;
        return this;
    }

    public GitLabGeoNodeBuilder selectiveSyncShards(final List<String> selectiveSyncShards) {
        this.selectiveSyncShards = selectiveSyncShards;
        return this;
    }

    public GitLabGeoNodeBuilder selectiveSyncNamespaceIds(final List<Long> selectiveSyncNamespaceIds) {
        this.selectiveSyncNamespaceIds = selectiveSyncNamespaceIds;
        return this;
    }

    public GitLabGeoNodeBuilder selectiveSyncOrganizationIds(final List<Long> selectiveSyncOrganizationIds) {
        this.selectiveSyncOrganizationIds = selectiveSyncOrganizationIds;
        return this;
    }

    public GitLabGeoNodeBuilder minimumReverificationInterval(final Integer minimumReverificationInterval) {
        this.minimumReverificationInterval = minimumReverificationInterval;
        return this;
    }

    public GitLabGeoNodeBuilder blobDownloadTimeout(final Integer blobDownloadTimeout) {
        this.blobDownloadTimeout = blobDownloadTimeout;
        return this;
    }

    public GitLabGeoNodeBuilder checksumMismatchReportThreshold(final Integer checksumMismatchReportThreshold) {
        this.checksumMismatchReportThreshold = checksumMismatchReportThreshold;
        return this;
    }

    public GitLabGeoNodeBuilder checksumMismatchSelfHealCooldownMinutes(final Integer checksumMismatchSelfHealCooldownMinutes) {
        this.checksumMismatchSelfHealCooldownMinutes = checksumMismatchSelfHealCooldownMinutes;
        return this;
    }

    public GitLabGeoNodeBuilder syncObjectStorage(final Boolean syncObjectStorage) {
        this.syncObjectStorage = syncObjectStorage;
        return this;
    }

    public GitLabGeoNodeBuilder cloneProtocol(final String cloneProtocol) {
        this.cloneProtocol = cloneProtocol;
        return this;
    }

    public GitLabGeoNodeBuilder webEditUrl(final String webEditUrl) {
        this.webEditUrl = webEditUrl;
        return this;
    }

    public GitLabGeoNodeBuilder webGeoReplicationDetailsUrl(final String webGeoReplicationDetailsUrl) {
        this.webGeoReplicationDetailsUrl = webGeoReplicationDetailsUrl;
        return this;
    }

    public GitLabGeoNodeBuilder links(final GitLabGeoNodeLinks links) {
        this.links = links;
        return this;
    }

    public GitLabGeoNode build() {
        return new GitLabGeoNode(id, name, url, internalUrl, primary, enabled, current, filesMaxCapacity, reposMaxCapacity, verificationMaxCapacity, containerRepositoriesMaxCapacity, selectiveSyncType, selectiveSyncShards, selectiveSyncNamespaceIds, selectiveSyncOrganizationIds, minimumReverificationInterval, blobDownloadTimeout, checksumMismatchReportThreshold, checksumMismatchSelfHealCooldownMinutes, syncObjectStorage, cloneProtocol, webEditUrl, webGeoReplicationDetailsUrl, links);
    }
}

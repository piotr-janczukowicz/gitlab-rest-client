package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSite(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String url,
        @Nullable String internalUrl,
        @Nullable Boolean primary,
        @Nullable Boolean enabled,
        @Nullable Boolean current,
        @Nullable Integer filesMaxCapacity,
        @Nullable Integer reposMaxCapacity,
        @Nullable Integer verificationMaxCapacity,
        @Nullable Integer containerRepositoriesMaxCapacity,
        @Nullable String selectiveSyncType,
        @Nullable List<String> selectiveSyncShards,
        @Nullable List<Long> selectiveSyncNamespaceIds,
        @Nullable List<Long> selectiveSyncOrganizationIds,
        @Nullable Integer minimumReverificationInterval,
        @Nullable Integer blobDownloadTimeout,
        @Nullable Integer checksumMismatchReportThreshold,
        @Nullable Integer checksumMismatchSelfHealCooldownMinutes,
        @Nullable Boolean syncObjectStorage,
        @Nullable String webEditUrl,
        @Nullable String webGeoReplicationDetailsUrl,
        @JsonProperty("_links") @Nullable GitLabGeoSiteLinks links) {}

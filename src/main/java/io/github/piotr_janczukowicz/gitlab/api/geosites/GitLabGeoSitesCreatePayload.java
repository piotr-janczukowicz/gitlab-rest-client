package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSitesCreatePayload(
        @Nullable Boolean primary,
        @Nullable Boolean enabled,
        String name,
        String url,
        @Nullable String internalUrl,
        @Nullable Integer filesMaxCapacity,
        @Nullable Integer reposMaxCapacity,
        @Nullable Integer verificationMaxCapacity,
        @Nullable Integer containerRepositoriesMaxCapacity,
        @Nullable Boolean syncObjectStorage,
        @Nullable String selectiveSyncType,
        @Nullable List<String> selectiveSyncShards,
        @Nullable List<Long> selectiveSyncNamespaceIds,
        @Nullable List<Long> selectiveSyncOrganizationIds,
        @Nullable Integer minimumReverificationInterval,
        @Nullable Integer checksumMismatchReportThreshold,
        @Nullable Integer checksumMismatchSelfHealCooldownMinutes,
        @Nullable Integer blobDownloadTimeout) {
    public GitLabGeoSitesCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireAtLeast(filesMaxCapacity, 0, "filesMaxCapacity");
        requireAtLeast(reposMaxCapacity, 0, "reposMaxCapacity");
        requireAtLeast(verificationMaxCapacity, 0, "verificationMaxCapacity");
        requireAtLeast(containerRepositoriesMaxCapacity, 0, "containerRepositoriesMaxCapacity");
        selectiveSyncShards = ListUtils.copy(selectiveSyncShards);
        selectiveSyncNamespaceIds = ListUtils.copy(selectiveSyncNamespaceIds);
        selectiveSyncOrganizationIds = ListUtils.copy(selectiveSyncOrganizationIds);
        requireBetween(blobDownloadTimeout, 1, 86_400, "blobDownloadTimeout");
    }
}

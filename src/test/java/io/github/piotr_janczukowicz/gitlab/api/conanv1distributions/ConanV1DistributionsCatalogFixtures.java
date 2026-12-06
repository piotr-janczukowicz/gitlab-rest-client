package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import java.util.Map;

public final class ConanV1DistributionsCatalogFixtures {

    private ConanV1DistributionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabPackageConanPackageManifest packageConanPackageManifest() {
        return GitLabPackageConanPackageManifestBuilder.builder()
                .packageUrls(Map.of("key", "value"))
                .build();
    }

    public static GitLabPackageConanPackageSnapshot packageConanPackageSnapshot() {
        return GitLabPackageConanPackageSnapshotBuilder.builder()
                .packageSnapshot(Map.of("key", "value"))
                .build();
    }

    public static GitLabPackageConanRecipeManifest packageConanRecipeManifest() {
        return GitLabPackageConanRecipeManifestBuilder.builder()
                .recipeUrls(Map.of("key", "value"))
                .build();
    }

    public static GitLabPackageConanRecipeSnapshot packageConanRecipeSnapshot() {
        return GitLabPackageConanRecipeSnapshotBuilder.builder()
                .recipeSnapshot(Map.of("key", "value"))
                .build();
    }

    public static GitLabPackageConanUploadUrls packageConanUploadUrls() {
        return GitLabPackageConanUploadUrlsBuilder.builder()
                .uploadUrls(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter
            projectConanV1DistributionsCallProjectV1ConansSearchFilter() {
        return GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder.builder()
                .q("q")
                .ignorecase(true)
                .build();
    }

    public static GitLabProjectConanV1DistributionsCallV1ConansSearchFilter
            projectConanV1DistributionsCallV1ConansSearchFilter() {
        return GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder.builder()
                .q("q")
                .ignorecase(true)
                .build();
    }
}

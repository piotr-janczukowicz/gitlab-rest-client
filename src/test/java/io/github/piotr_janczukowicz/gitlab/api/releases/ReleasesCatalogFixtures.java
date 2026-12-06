package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;
import java.time.Instant;
import java.util.List;

public final class ReleasesCatalogFixtures {

    private ReleasesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectReleasesCreateAssets projectReleasesCreateAssets() {
        return GitLabProjectReleasesCreateAssetsBuilder.builder()
                .links(List.of(projectReleasesCreateAssetsLink()))
                .build();
    }

    public static GitLabProjectReleasesCreateAssetsLink projectReleasesCreateAssetsLink() {
        return GitLabProjectReleasesCreateAssetsLinkBuilder.builder()
                .name("name")
                .url("url")
                .directAssetPath("direct_asset_path")
                .filepath("filepath")
                .linkType(GitLabReleaseLinkType.OTHER)
                .build();
    }

    public static GitLabProjectReleasesCreatePayload projectReleasesCreatePayload() {
        return GitLabProjectReleasesCreatePayloadBuilder.builder()
                .tagName("tag_name")
                .tagMessage("tag_message")
                .name("name")
                .description("description")
                .ref("ref")
                .assets(projectReleasesCreateAssets())
                .milestones(List.of("milestone"))
                .releasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .legacyCatalogPublish(true)
                .build();
    }

    public static GitLabProjectReleasesGetFilter projectReleasesGetFilter() {
        return GitLabProjectReleasesGetFilterBuilder.builder()
                .includeHtmlDescription(true)
                .build();
    }

    public static GitLabProjectReleasesListFilter projectReleasesListFilter() {
        return GitLabProjectReleasesListFilterBuilder.builder()
                .orderBy(GitLabProjectReleasesListOrderBy.RELEASED_AT)
                .sort(GitLabProjectReleasesListSort.ASC)
                .includeHtmlDescription(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectReleasesUpdatePayload projectReleasesUpdatePayload() {
        return GitLabProjectReleasesUpdatePayloadBuilder.builder()
                .name("name")
                .description("description")
                .releasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .milestones(List.of("milestone"))
                .build();
    }
}

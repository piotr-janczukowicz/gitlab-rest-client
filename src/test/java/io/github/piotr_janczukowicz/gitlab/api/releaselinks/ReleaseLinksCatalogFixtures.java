package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;

public final class ReleaseLinksCatalogFixtures {

    private ReleaseLinksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectReleaseLinksCreatePayload projectReleaseLinksCreatePayload() {
        return GitLabProjectReleaseLinksCreatePayloadBuilder.builder()
                .name("name")
                .url("url")
                .directAssetPath("direct_asset_path")
                .filepath("filepath")
                .linkType(GitLabReleaseLinkType.OTHER)
                .build();
    }

    public static GitLabProjectReleaseLinksUpdatePayload projectReleaseLinksUpdatePayload() {
        return GitLabProjectReleaseLinksUpdatePayloadBuilder.builder()
                .name("name")
                .directAssetPath("direct_asset_path")
                .filepath("filepath")
                .linkType(GitLabReleaseLinkType.OTHER)
                .build();
    }
}

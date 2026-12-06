package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

public final class GroupBadgesCatalogFixtures {

    private GroupBadgesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupBadgesCreatePayload groupBadgesCreatePayload() {
        return GitLabGroupBadgesCreatePayloadBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .name("name")
                .build();
    }

    public static GitLabGroupBadgesGetRenderFilter groupBadgesGetRenderFilter() {
        return GitLabGroupBadgesGetRenderFilterBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .build();
    }

    public static GitLabGroupBadgesListFilter groupBadgesListFilter() {
        return GitLabGroupBadgesListFilterBuilder.builder().name("name").build();
    }

    public static GitLabGroupBadgesUpdatePayload groupBadgesUpdatePayload() {
        return GitLabGroupBadgesUpdatePayloadBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .name("name")
                .build();
    }
}

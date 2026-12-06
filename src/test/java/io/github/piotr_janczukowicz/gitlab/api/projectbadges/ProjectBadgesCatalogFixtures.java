package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

public final class ProjectBadgesCatalogFixtures {

    private ProjectBadgesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectBadgesCreatePayload projectBadgesCreatePayload() {
        return GitLabProjectBadgesCreatePayloadBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .name("name")
                .build();
    }

    public static GitLabProjectBadgesGetRenderFilter projectBadgesGetRenderFilter() {
        return GitLabProjectBadgesGetRenderFilterBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .build();
    }

    public static GitLabProjectBadgesListFilter projectBadgesListFilter() {
        return GitLabProjectBadgesListFilterBuilder.builder().name("name").build();
    }

    public static GitLabProjectBadgesUpdatePayload projectBadgesUpdatePayload() {
        return GitLabProjectBadgesUpdatePayloadBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .name("name")
                .build();
    }
}

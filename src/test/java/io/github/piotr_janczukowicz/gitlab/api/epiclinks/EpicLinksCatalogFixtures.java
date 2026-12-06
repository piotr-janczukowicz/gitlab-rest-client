package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

public final class EpicLinksCatalogFixtures {

    private EpicLinksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupEpicLinksCreatePayload groupEpicLinksCreatePayload() {
        return GitLabGroupEpicLinksCreatePayloadBuilder.builder()
                .title("Epic title")
                .confidential(true)
                .build();
    }

    public static GitLabGroupEpicLinksUpdatePayload groupEpicLinksUpdatePayload() {
        return GitLabGroupEpicLinksUpdatePayloadBuilder.builder()
                .moveBeforeId(3_000_000_000L)
                .moveAfterId(3_000_000_000L)
                .build();
    }
}

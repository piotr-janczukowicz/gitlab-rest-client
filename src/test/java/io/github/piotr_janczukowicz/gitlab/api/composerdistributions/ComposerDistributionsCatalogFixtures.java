package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

public final class ComposerDistributionsCatalogFixtures {

    private ComposerDistributionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectComposerDistributionsCallArchiveFilter projectComposerDistributionsCallArchiveFilter() {
        return GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder()
                .sha("sha")
                .build();
    }

    public static GitLabProjectComposerDistributionsCreatePayload projectComposerDistributionsCreatePayload() {
        return GitLabProjectComposerDistributionsCreatePayloadBuilder.builder()
                .branch("release")
                .build();
    }
}

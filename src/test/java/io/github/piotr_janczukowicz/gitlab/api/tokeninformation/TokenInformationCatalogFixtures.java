package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

public final class TokenInformationCatalogFixtures {

    private TokenInformationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabTokenInformationCreatePayload tokenInformationCreatePayload() {
        return GitLabTokenInformationCreatePayloadBuilder.builder()
                .token("token")
                .build();
    }

    public static GitLabTokenInformationDeleteFilter tokenInformationDeleteFilter() {
        return GitLabTokenInformationDeleteFilterBuilder.builder()
                .token("token")
                .build();
    }
}

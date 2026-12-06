package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

public final class GroupApplicationsCatalogFixtures {

    private GroupApplicationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupApplicationsCreatePayload groupApplicationsCreatePayload() {
        return GitLabGroupApplicationsCreatePayloadBuilder.builder()
                .name("MyApplication")
                .redirectUri("https://redirect.uri")
                .scopes("scopes")
                .confidential(true)
                .build();
    }

    public static GitLabGroupApplicationsUpdatePayload groupApplicationsUpdatePayload() {
        return GitLabGroupApplicationsUpdatePayloadBuilder.builder()
                .name("name")
                .scopes("scopes")
                .build();
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import java.util.List;

public final class GroupApplicationsCatalogFixtures {

    private GroupApplicationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupApplicationsCreateGranularScope groupApplicationsCreateGranularScope() {
        return GitLabGroupApplicationsCreateGranularScopeBuilder.builder()
                .access(GitLabGroupApplicationsCreateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupApplicationsCreatePayload groupApplicationsCreatePayload() {
        return GitLabGroupApplicationsCreatePayloadBuilder.builder()
                .name("MyApplication")
                .redirectUri("https://redirect.uri")
                .scopes("scopes")
                .confidential(true)
                .granularScopes(List.of(groupApplicationsCreateGranularScope()))
                .build();
    }

    public static GitLabGroupApplicationsUpdateGranularScope groupApplicationsUpdateGranularScope() {
        return GitLabGroupApplicationsUpdateGranularScopeBuilder.builder()
                .access(GitLabGroupApplicationsUpdateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupApplicationsUpdatePayload groupApplicationsUpdatePayload() {
        return GitLabGroupApplicationsUpdatePayloadBuilder.builder()
                .name("name")
                .scopes("scopes")
                .granularScopes(List.of(groupApplicationsUpdateGranularScope()))
                .build();
    }
}

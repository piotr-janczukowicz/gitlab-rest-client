package io.github.piotr_janczukowicz.gitlab.api.applications;

import java.util.List;

public final class ApplicationsCatalogFixtures {

    private ApplicationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabApplicationsCreateGranularScope applicationsCreateGranularScope() {
        return GitLabApplicationsCreateGranularScopeBuilder.builder()
                .access(GitLabApplicationsCreateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabApplicationsCreatePayload applicationsCreatePayload() {
        return GitLabApplicationsCreatePayloadBuilder.builder()
                .name("MyApplication")
                .redirectUri("https://redirect.uri")
                .scopes("scopes")
                .confidential(true)
                .granularScopes(List.of(applicationsCreateGranularScope()))
                .build();
    }
}

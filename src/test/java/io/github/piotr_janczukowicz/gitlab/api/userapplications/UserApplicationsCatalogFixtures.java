package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import java.util.List;

public final class UserApplicationsCatalogFixtures {

    private UserApplicationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUserApplicationsCreateGranularScope userApplicationsCreateGranularScope() {
        return GitLabUserApplicationsCreateGranularScopeBuilder.builder()
                .access(GitLabUserApplicationsCreateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabUserApplicationsCreatePayload userApplicationsCreatePayload() {
        return GitLabUserApplicationsCreatePayloadBuilder.builder()
                .name("MyApplication")
                .redirectUri("https://redirect.uri")
                .scopes("scopes")
                .confidential(true)
                .granularScopes(List.of(userApplicationsCreateGranularScope()))
                .build();
    }

    public static GitLabUserApplicationsUpdateGranularScope userApplicationsUpdateGranularScope() {
        return GitLabUserApplicationsUpdateGranularScopeBuilder.builder()
                .access(GitLabUserApplicationsUpdateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabUserApplicationsUpdatePayload userApplicationsUpdatePayload() {
        return GitLabUserApplicationsUpdatePayloadBuilder.builder()
                .name("name")
                .scopes("scopes")
                .granularScopes(List.of(userApplicationsUpdateGranularScope()))
                .build();
    }
}

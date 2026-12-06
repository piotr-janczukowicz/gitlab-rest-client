package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import java.time.LocalDate;
import java.util.List;

public final class UserTokensCatalogFixtures {

    private UserTokensCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUserTokensCreateGranularScope userTokensCreateGranularScope() {
        return GitLabUserTokensCreateGranularScopeBuilder.builder()
                .access(GitLabUserTokensCreateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabUserTokensCreatePayload userTokensCreatePayload() {
        return GitLabUserTokensCreatePayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of(GitLabUserTokensCreateScope.API))
                .build();
    }
}

package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import java.time.Instant;
import java.util.List;

public final class DeployTokensCatalogFixtures {

    private DeployTokensCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDeployToken deployToken() {
        return GitLabDeployTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("MyToken")
                .username("gitlab+deploy-token-1")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .scopes(List.of("read_repository"))
                .revoked(true)
                .expired(true)
                .build();
    }

    public static GitLabDeployTokenWithToken deployTokenWithToken() {
        return GitLabDeployTokenWithTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("MyToken")
                .username("gitlab+deploy-token-1")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .scopes(List.of("read_repository"))
                .revoked(true)
                .expired(true)
                .token("jMRvtPNxrn3crTAGukpZ")
                .build();
    }

    public static GitLabGroupDeployTokensCreatePayload groupDeployTokensCreatePayload() {
        return GitLabGroupDeployTokensCreatePayloadBuilder.builder()
                .name("name")
                .scopes(List.of(GitLabDeployTokenScope.READ_REPOSITORY))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .username("username")
                .build();
    }

    public static GitLabGroupDeployTokensListFilter groupDeployTokensListFilter() {
        return GitLabGroupDeployTokensListFilterBuilder.builder().active(true).build();
    }

    public static GitLabInstanceDeployTokensListFilter instanceDeployTokensListFilter() {
        return GitLabInstanceDeployTokensListFilterBuilder.builder()
                .active(true)
                .build();
    }

    public static GitLabProjectDeployTokensCreatePayload projectDeployTokensCreatePayload() {
        return GitLabProjectDeployTokensCreatePayloadBuilder.builder()
                .name("name")
                .scopes(List.of(GitLabDeployTokenScope.READ_REPOSITORY))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .username("username")
                .build();
    }

    public static GitLabProjectDeployTokensListFilter projectDeployTokensListFilter() {
        return GitLabProjectDeployTokensListFilterBuilder.builder().active(true).build();
    }
}

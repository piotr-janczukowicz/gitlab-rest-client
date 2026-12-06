package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import java.time.Instant;

public final class UserSshAndGpgKeysCatalogFixtures {

    private UserSshAndGpgKeysCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUserSshAndGpgKeysCreatePayload userSshAndGpgKeysCreatePayload() {
        return GitLabUserSshAndGpgKeysCreatePayloadBuilder.builder()
                .key("key")
                .title("title")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .usageType(GitLabUserSshAndGpgKeysCreateUsageType.AUTH_AND_SIGNING)
                .build();
    }
}

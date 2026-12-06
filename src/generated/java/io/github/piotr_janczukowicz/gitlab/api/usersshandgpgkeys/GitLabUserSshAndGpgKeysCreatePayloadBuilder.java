package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUserSshAndGpgKeysCreatePayloadBuilder {

    private String key;
    private String title;
    private Instant expiresAt;
    private GitLabUserSshAndGpgKeysCreateUsageType usageType;

    private GitLabUserSshAndGpgKeysCreatePayloadBuilder() {}

    public static GitLabUserSshAndGpgKeysCreatePayloadBuilder builder() {
        return new GitLabUserSshAndGpgKeysCreatePayloadBuilder();
    }

    public static GitLabUserSshAndGpgKeysCreatePayloadBuilder builder(final GitLabUserSshAndGpgKeysCreatePayload from) {
        return new GitLabUserSshAndGpgKeysCreatePayloadBuilder()
                .key(from.key())
                .title(from.title())
                .expiresAt(from.expiresAt())
                .usageType(from.usageType());
    }

    public GitLabUserSshAndGpgKeysCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabUserSshAndGpgKeysCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUserSshAndGpgKeysCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabUserSshAndGpgKeysCreatePayloadBuilder usageType(final GitLabUserSshAndGpgKeysCreateUsageType usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabUserSshAndGpgKeysCreatePayload build() {
        return new GitLabUserSshAndGpgKeysCreatePayload(key, title, expiresAt, usageType);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabKeysCreateUsersKeyPayloadBuilder {

    private String key;
    private String title;
    private Instant expiresAt;
    private GitLabKeysCreateUsersKeyUsageType usageType;

    private GitLabKeysCreateUsersKeyPayloadBuilder() {}

    public static GitLabKeysCreateUsersKeyPayloadBuilder builder() {
        return new GitLabKeysCreateUsersKeyPayloadBuilder();
    }

    public static GitLabKeysCreateUsersKeyPayloadBuilder builder(final GitLabKeysCreateUsersKeyPayload from) {
        return new GitLabKeysCreateUsersKeyPayloadBuilder()
                .key(from.key())
                .title(from.title())
                .expiresAt(from.expiresAt())
                .usageType(from.usageType());
    }

    public GitLabKeysCreateUsersKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabKeysCreateUsersKeyPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabKeysCreateUsersKeyPayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabKeysCreateUsersKeyPayloadBuilder usageType(final GitLabKeysCreateUsersKeyUsageType usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabKeysCreateUsersKeyPayload build() {
        return new GitLabKeysCreateUsersKeyPayload(key, title, expiresAt, usageType);
    }
}

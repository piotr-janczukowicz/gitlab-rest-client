package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSshKeyBuilder {

    private Long id;
    private String title;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant lastUsedAt;
    private String key;
    private String usageType;

    private GitLabSshKeyBuilder() {}

    public static GitLabSshKeyBuilder builder() {
        return new GitLabSshKeyBuilder();
    }

    public static GitLabSshKeyBuilder builder(final GitLabSshKey from) {
        return new GitLabSshKeyBuilder()
                .id(from.id())
                .title(from.title())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .lastUsedAt(from.lastUsedAt())
                .key(from.key())
                .usageType(from.usageType());
    }

    public GitLabSshKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSshKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabSshKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSshKeyBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabSshKeyBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabSshKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSshKeyBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabSshKey build() {
        return new GitLabSshKey(id, title, createdAt, expiresAt, lastUsedAt, key, usageType);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserPublic;
import java.time.Instant;

@Generated
public final class GitLabSshKeyWithUserBuilder {

    private Long id;
    private String title;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant lastUsedAt;
    private String key;
    private String usageType;
    private GitLabUserPublic user;

    private GitLabSshKeyWithUserBuilder() {}

    public static GitLabSshKeyWithUserBuilder builder() {
        return new GitLabSshKeyWithUserBuilder();
    }

    public static GitLabSshKeyWithUserBuilder builder(final GitLabSshKeyWithUser from) {
        return new GitLabSshKeyWithUserBuilder()
                .id(from.id())
                .title(from.title())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .lastUsedAt(from.lastUsedAt())
                .key(from.key())
                .usageType(from.usageType())
                .user(from.user());
    }

    public GitLabSshKeyWithUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSshKeyWithUserBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabSshKeyWithUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSshKeyWithUserBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabSshKeyWithUserBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabSshKeyWithUserBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSshKeyWithUserBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabSshKeyWithUserBuilder user(final GitLabUserPublic user) {
        this.user = user;
        return this;
    }

    public GitLabSshKeyWithUser build() {
        return new GitLabSshKeyWithUser(id, title, createdAt, expiresAt, lastUsedAt, key, usageType, user);
    }
}

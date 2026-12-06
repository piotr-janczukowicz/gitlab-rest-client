package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSshKeyWithUserIdBuilder {

    private Long id;
    private String title;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant lastUsedAt;
    private String usageType;
    private Long userId;

    private GitLabSshKeyWithUserIdBuilder() {}

    public static GitLabSshKeyWithUserIdBuilder builder() {
        return new GitLabSshKeyWithUserIdBuilder();
    }

    public static GitLabSshKeyWithUserIdBuilder builder(final GitLabSshKeyWithUserId from) {
        return new GitLabSshKeyWithUserIdBuilder()
                .id(from.id())
                .title(from.title())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .lastUsedAt(from.lastUsedAt())
                .usageType(from.usageType())
                .userId(from.userId());
    }

    public GitLabSshKeyWithUserIdBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabSshKeyWithUserIdBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabSshKeyWithUserId build() {
        return new GitLabSshKeyWithUserId(id, title, createdAt, expiresAt, lastUsedAt, usageType, userId);
    }
}

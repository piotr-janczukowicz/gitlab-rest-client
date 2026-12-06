package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabDeployKeyBuilder {

    private Long id;
    private String title;
    private Instant createdAt;
    private Instant expiresAt;
    private Instant lastUsedAt;
    private String key;
    private String usageType;
    private String fingerprint;
    private String fingerprintSha256;
    private List<GitLabProjectIdentity> projectsWithWriteAccess;
    private List<GitLabProjectIdentity> projectsWithReadonlyAccess;

    private GitLabDeployKeyBuilder() {}

    public static GitLabDeployKeyBuilder builder() {
        return new GitLabDeployKeyBuilder();
    }

    public static GitLabDeployKeyBuilder builder(final GitLabDeployKey from) {
        return new GitLabDeployKeyBuilder()
                .id(from.id())
                .title(from.title())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .lastUsedAt(from.lastUsedAt())
                .key(from.key())
                .usageType(from.usageType())
                .fingerprint(from.fingerprint())
                .fingerprintSha256(from.fingerprintSha256())
                .projectsWithWriteAccess(from.projectsWithWriteAccess())
                .projectsWithReadonlyAccess(from.projectsWithReadonlyAccess());
    }

    public GitLabDeployKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeployKeyBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabDeployKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeployKeyBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDeployKeyBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabDeployKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeployKeyBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabDeployKeyBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabDeployKeyBuilder fingerprintSha256(final String fingerprintSha256) {
        this.fingerprintSha256 = fingerprintSha256;
        return this;
    }

    public GitLabDeployKeyBuilder projectsWithWriteAccess(final List<GitLabProjectIdentity> projectsWithWriteAccess) {
        this.projectsWithWriteAccess = projectsWithWriteAccess;
        return this;
    }

    public GitLabDeployKeyBuilder projectsWithReadonlyAccess(final List<GitLabProjectIdentity> projectsWithReadonlyAccess) {
        this.projectsWithReadonlyAccess = projectsWithReadonlyAccess;
        return this;
    }

    public GitLabDeployKey build() {
        return new GitLabDeployKey(id, title, createdAt, expiresAt, lastUsedAt, key, usageType, fingerprint, fingerprintSha256, projectsWithWriteAccess, projectsWithReadonlyAccess);
    }
}

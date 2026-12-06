package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectIdentity;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabDeployKeysProjectBuilder {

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
    private Boolean canPush;

    private GitLabDeployKeysProjectBuilder() {}

    public static GitLabDeployKeysProjectBuilder builder() {
        return new GitLabDeployKeysProjectBuilder();
    }

    public static GitLabDeployKeysProjectBuilder builder(final GitLabDeployKeysProject from) {
        return new GitLabDeployKeysProjectBuilder()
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
                .projectsWithReadonlyAccess(from.projectsWithReadonlyAccess())
                .canPush(from.canPush());
    }

    public GitLabDeployKeysProjectBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeployKeysProjectBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabDeployKeysProjectBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeployKeysProjectBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDeployKeysProjectBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabDeployKeysProjectBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeployKeysProjectBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabDeployKeysProjectBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabDeployKeysProjectBuilder fingerprintSha256(final String fingerprintSha256) {
        this.fingerprintSha256 = fingerprintSha256;
        return this;
    }

    public GitLabDeployKeysProjectBuilder projectsWithWriteAccess(final List<GitLabProjectIdentity> projectsWithWriteAccess) {
        this.projectsWithWriteAccess = projectsWithWriteAccess;
        return this;
    }

    public GitLabDeployKeysProjectBuilder projectsWithReadonlyAccess(final List<GitLabProjectIdentity> projectsWithReadonlyAccess) {
        this.projectsWithReadonlyAccess = projectsWithReadonlyAccess;
        return this;
    }

    public GitLabDeployKeysProjectBuilder canPush(final Boolean canPush) {
        this.canPush = canPush;
        return this;
    }

    public GitLabDeployKeysProject build() {
        return new GitLabDeployKeysProject(id, title, createdAt, expiresAt, lastUsedAt, key, usageType, fingerprint, fingerprintSha256, projectsWithWriteAccess, projectsWithReadonlyAccess, canPush);
    }
}

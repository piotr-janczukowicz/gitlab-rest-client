package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabDeployKeyWithUserBuilder {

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
    private GitLabUserPublic user;
    private List<Map<String, Object>> deployKeysProjects;

    private GitLabDeployKeyWithUserBuilder() {}

    public static GitLabDeployKeyWithUserBuilder builder() {
        return new GitLabDeployKeyWithUserBuilder();
    }

    public static GitLabDeployKeyWithUserBuilder builder(final GitLabDeployKeyWithUser from) {
        return new GitLabDeployKeyWithUserBuilder()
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
                .user(from.user())
                .deployKeysProjects(from.deployKeysProjects());
    }

    public GitLabDeployKeyWithUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder usageType(final String usageType) {
        this.usageType = usageType;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder fingerprintSha256(final String fingerprintSha256) {
        this.fingerprintSha256 = fingerprintSha256;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder projectsWithWriteAccess(final List<GitLabProjectIdentity> projectsWithWriteAccess) {
        this.projectsWithWriteAccess = projectsWithWriteAccess;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder projectsWithReadonlyAccess(final List<GitLabProjectIdentity> projectsWithReadonlyAccess) {
        this.projectsWithReadonlyAccess = projectsWithReadonlyAccess;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder user(final GitLabUserPublic user) {
        this.user = user;
        return this;
    }

    public GitLabDeployKeyWithUserBuilder deployKeysProjects(final List<Map<String, Object>> deployKeysProjects) {
        this.deployKeysProjects = deployKeysProjects;
        return this;
    }

    public GitLabDeployKeyWithUser build() {
        return new GitLabDeployKeyWithUser(id, title, createdAt, expiresAt, lastUsedAt, key, usageType, fingerprint, fingerprintSha256, projectsWithWriteAccess, projectsWithReadonlyAccess, user, deployKeysProjects);
    }
}

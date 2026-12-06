package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupListManageSshKeysFilterBuilder {

    private Instant createdBefore;
    private Instant createdAfter;
    private Instant expiresBefore;
    private Instant expiresAfter;

    private GitLabGroupListManageSshKeysFilterBuilder() {}

    public static GitLabGroupListManageSshKeysFilterBuilder builder() {
        return new GitLabGroupListManageSshKeysFilterBuilder();
    }

    public static GitLabGroupListManageSshKeysFilterBuilder builder(final GitLabGroupListManageSshKeysFilter from) {
        return new GitLabGroupListManageSshKeysFilterBuilder()
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .expiresBefore(from.expiresBefore())
                .expiresAfter(from.expiresAfter());
    }

    public GitLabGroupListManageSshKeysFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListManageSshKeysFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListManageSshKeysFilterBuilder expiresBefore(final Instant expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabGroupListManageSshKeysFilterBuilder expiresAfter(final Instant expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabGroupListManageSshKeysFilter build() {
        return new GitLabGroupListManageSshKeysFilter(createdBefore, createdAfter, expiresBefore, expiresAfter);
    }
}

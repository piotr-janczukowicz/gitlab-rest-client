package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabGroupListManageResourceAccessTokensFilterBuilder {

    private Boolean revoked;
    private GitLabGroupListManageResourceAccessTokensState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabGroupListManageResourceAccessTokensFilterBuilder() {}

    public static GitLabGroupListManageResourceAccessTokensFilterBuilder builder() {
        return new GitLabGroupListManageResourceAccessTokensFilterBuilder();
    }

    public static GitLabGroupListManageResourceAccessTokensFilterBuilder builder(final GitLabGroupListManageResourceAccessTokensFilter from) {
        return new GitLabGroupListManageResourceAccessTokensFilterBuilder()
                .revoked(from.revoked())
                .state(from.state())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .lastUsedBefore(from.lastUsedBefore())
                .lastUsedAfter(from.lastUsedAfter())
                .expiresBefore(from.expiresBefore())
                .expiresAfter(from.expiresAfter())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder state(final GitLabGroupListManageResourceAccessTokensState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListManageResourceAccessTokensFilter build() {
        return new GitLabGroupListManageResourceAccessTokensFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

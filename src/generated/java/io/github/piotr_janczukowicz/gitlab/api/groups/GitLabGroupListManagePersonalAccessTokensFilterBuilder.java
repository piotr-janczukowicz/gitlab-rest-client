package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabGroupListManagePersonalAccessTokensFilterBuilder {

    private Boolean revoked;
    private GitLabGroupListManagePersonalAccessTokensState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabGroupListManagePersonalAccessTokensFilterBuilder() {}

    public static GitLabGroupListManagePersonalAccessTokensFilterBuilder builder() {
        return new GitLabGroupListManagePersonalAccessTokensFilterBuilder();
    }

    public static GitLabGroupListManagePersonalAccessTokensFilterBuilder builder(final GitLabGroupListManagePersonalAccessTokensFilter from) {
        return new GitLabGroupListManagePersonalAccessTokensFilterBuilder()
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

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder state(final GitLabGroupListManagePersonalAccessTokensState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListManagePersonalAccessTokensFilter build() {
        return new GitLabGroupListManagePersonalAccessTokensFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

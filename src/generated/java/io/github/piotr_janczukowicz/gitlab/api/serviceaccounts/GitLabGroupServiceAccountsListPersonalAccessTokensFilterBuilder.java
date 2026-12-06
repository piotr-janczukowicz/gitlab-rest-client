package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder {

    private Boolean revoked;
    private GitLabGroupServiceAccountsListPersonalAccessTokensState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder() {}

    public static GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder builder() {
        return new GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder();
    }

    public static GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder builder(final GitLabGroupServiceAccountsListPersonalAccessTokensFilter from) {
        return new GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder()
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

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder state(final GitLabGroupServiceAccountsListPersonalAccessTokensState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupServiceAccountsListPersonalAccessTokensFilter build() {
        return new GitLabGroupServiceAccountsListPersonalAccessTokensFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

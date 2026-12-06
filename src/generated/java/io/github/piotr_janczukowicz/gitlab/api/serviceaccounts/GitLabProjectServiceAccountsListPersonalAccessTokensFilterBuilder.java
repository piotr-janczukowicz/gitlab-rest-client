package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder {

    private Boolean revoked;
    private GitLabProjectServiceAccountsListPersonalAccessTokensState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder() {}

    public static GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder builder() {
        return new GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder();
    }

    public static GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder builder(final GitLabProjectServiceAccountsListPersonalAccessTokensFilter from) {
        return new GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder()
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

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder state(final GitLabProjectServiceAccountsListPersonalAccessTokensState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectServiceAccountsListPersonalAccessTokensFilter build() {
        return new GitLabProjectServiceAccountsListPersonalAccessTokensFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

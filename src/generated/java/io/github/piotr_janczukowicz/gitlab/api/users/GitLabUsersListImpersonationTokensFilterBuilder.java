package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabUsersListImpersonationTokensFilterBuilder {

    private Boolean revoked;
    private GitLabUsersListImpersonationTokensState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabUsersListImpersonationTokensFilterBuilder() {}

    public static GitLabUsersListImpersonationTokensFilterBuilder builder() {
        return new GitLabUsersListImpersonationTokensFilterBuilder();
    }

    public static GitLabUsersListImpersonationTokensFilterBuilder builder(final GitLabUsersListImpersonationTokensFilter from) {
        return new GitLabUsersListImpersonationTokensFilterBuilder()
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

    public GitLabUsersListImpersonationTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder state(final GitLabUsersListImpersonationTokensState state) {
        this.state = state;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUsersListImpersonationTokensFilter build() {
        return new GitLabUsersListImpersonationTokensFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

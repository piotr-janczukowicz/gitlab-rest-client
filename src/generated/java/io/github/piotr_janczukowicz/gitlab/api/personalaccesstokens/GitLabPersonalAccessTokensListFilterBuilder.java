package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabPersonalAccessTokensListFilterBuilder {

    private Long userId;
    private Boolean revoked;
    private GitLabPersonalAccessTokensListState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabPersonalAccessTokensListFilterBuilder() {}

    public static GitLabPersonalAccessTokensListFilterBuilder builder() {
        return new GitLabPersonalAccessTokensListFilterBuilder();
    }

    public static GitLabPersonalAccessTokensListFilterBuilder builder(final GitLabPersonalAccessTokensListFilter from) {
        return new GitLabPersonalAccessTokensListFilterBuilder()
                .userId(from.userId())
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

    public GitLabPersonalAccessTokensListFilterBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder state(final GitLabPersonalAccessTokensListState state) {
        this.state = state;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabPersonalAccessTokensListFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabPersonalAccessTokensListFilter build() {
        return new GitLabPersonalAccessTokensListFilter(userId, revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

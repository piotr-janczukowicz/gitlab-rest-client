package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabGroupAccessTokensListFilterBuilder {

    private Boolean revoked;
    private GitLabGroupAccessTokensListState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabGroupAccessTokensListFilterBuilder() {}

    public static GitLabGroupAccessTokensListFilterBuilder builder() {
        return new GitLabGroupAccessTokensListFilterBuilder();
    }

    public static GitLabGroupAccessTokensListFilterBuilder builder(final GitLabGroupAccessTokensListFilter from) {
        return new GitLabGroupAccessTokensListFilterBuilder()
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

    public GitLabGroupAccessTokensListFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder state(final GitLabGroupAccessTokensListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupAccessTokensListFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAccessTokensListFilter build() {
        return new GitLabGroupAccessTokensListFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

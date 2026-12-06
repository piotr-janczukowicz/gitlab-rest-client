package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabProjectAccessTokensListFilterBuilder {

    private Boolean revoked;
    private GitLabProjectAccessTokensListState state;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private String search;
    private String sort;

    private GitLabProjectAccessTokensListFilterBuilder() {}

    public static GitLabProjectAccessTokensListFilterBuilder builder() {
        return new GitLabProjectAccessTokensListFilterBuilder();
    }

    public static GitLabProjectAccessTokensListFilterBuilder builder(final GitLabProjectAccessTokensListFilter from) {
        return new GitLabProjectAccessTokensListFilterBuilder()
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

    public GitLabProjectAccessTokensListFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder state(final GitLabProjectAccessTokensListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAccessTokensListFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAccessTokensListFilter build() {
        return new GitLabProjectAccessTokensListFilter(revoked, state, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter, expiresBefore, expiresAfter, search, sort);
    }
}

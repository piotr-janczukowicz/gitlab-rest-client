package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupEnterpriseUsersListFilterBuilder {

    private String username;
    private String search;
    private Boolean active;
    private Boolean blocked;
    private Instant createdAfter;
    private Instant createdBefore;
    private String twoFactor;

    private GitLabGroupEnterpriseUsersListFilterBuilder() {}

    public static GitLabGroupEnterpriseUsersListFilterBuilder builder() {
        return new GitLabGroupEnterpriseUsersListFilterBuilder();
    }

    public static GitLabGroupEnterpriseUsersListFilterBuilder builder(final GitLabGroupEnterpriseUsersListFilter from) {
        return new GitLabGroupEnterpriseUsersListFilterBuilder()
                .username(from.username())
                .search(from.search())
                .active(from.active())
                .blocked(from.blocked())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .twoFactor(from.twoFactor());
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder blocked(final Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilterBuilder twoFactor(final String twoFactor) {
        this.twoFactor = twoFactor;
        return this;
    }

    public GitLabGroupEnterpriseUsersListFilter build() {
        return new GitLabGroupEnterpriseUsersListFilter(username, search, active, blocked, createdAfter, createdBefore, twoFactor);
    }
}

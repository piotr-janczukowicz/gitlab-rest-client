package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupListSamlUsersFilterBuilder {

    private String username;
    private String search;
    private Boolean active;
    private Boolean blocked;
    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabGroupListSamlUsersFilterBuilder() {}

    public static GitLabGroupListSamlUsersFilterBuilder builder() {
        return new GitLabGroupListSamlUsersFilterBuilder();
    }

    public static GitLabGroupListSamlUsersFilterBuilder builder(final GitLabGroupListSamlUsersFilter from) {
        return new GitLabGroupListSamlUsersFilterBuilder()
                .username(from.username())
                .search(from.search())
                .active(from.active())
                .blocked(from.blocked())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabGroupListSamlUsersFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupListSamlUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListSamlUsersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListSamlUsersFilterBuilder blocked(final Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public GitLabGroupListSamlUsersFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListSamlUsersFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListSamlUsersFilter build() {
        return new GitLabGroupListSamlUsersFilter(username, search, active, blocked, createdAfter, createdBefore);
    }
}

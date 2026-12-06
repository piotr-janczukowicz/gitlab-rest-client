package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupListProvisionedUsersFilterBuilder {

    private String username;
    private String search;
    private Boolean active;
    private Boolean blocked;
    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabGroupListProvisionedUsersFilterBuilder() {}

    public static GitLabGroupListProvisionedUsersFilterBuilder builder() {
        return new GitLabGroupListProvisionedUsersFilterBuilder();
    }

    public static GitLabGroupListProvisionedUsersFilterBuilder builder(final GitLabGroupListProvisionedUsersFilter from) {
        return new GitLabGroupListProvisionedUsersFilterBuilder()
                .username(from.username())
                .search(from.search())
                .active(from.active())
                .blocked(from.blocked())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabGroupListProvisionedUsersFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilterBuilder blocked(final Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupListProvisionedUsersFilter build() {
        return new GitLabGroupListProvisionedUsersFilter(username, search, active, blocked, createdAfter, createdBefore);
    }
}

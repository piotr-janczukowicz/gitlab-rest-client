package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupMembersListFilterBuilder {

    private String query;
    private List<Long> userIds;
    private List<Integer> skipUsers;
    private Boolean showSeatInfo;
    private Boolean withSamlIdentity;

    private GitLabGroupMembersListFilterBuilder() {}

    public static GitLabGroupMembersListFilterBuilder builder() {
        return new GitLabGroupMembersListFilterBuilder();
    }

    public static GitLabGroupMembersListFilterBuilder builder(final GitLabGroupMembersListFilter from) {
        return new GitLabGroupMembersListFilterBuilder()
                .query(from.query())
                .userIds(from.userIds())
                .skipUsers(from.skipUsers())
                .showSeatInfo(from.showSeatInfo())
                .withSamlIdentity(from.withSamlIdentity());
    }

    public GitLabGroupMembersListFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabGroupMembersListFilterBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabGroupMembersListFilterBuilder skipUsers(final List<Integer> skipUsers) {
        this.skipUsers = skipUsers;
        return this;
    }

    public GitLabGroupMembersListFilterBuilder showSeatInfo(final Boolean showSeatInfo) {
        this.showSeatInfo = showSeatInfo;
        return this;
    }

    public GitLabGroupMembersListFilterBuilder withSamlIdentity(final Boolean withSamlIdentity) {
        this.withSamlIdentity = withSamlIdentity;
        return this;
    }

    public GitLabGroupMembersListFilter build() {
        return new GitLabGroupMembersListFilter(query, userIds, skipUsers, showSeatInfo, withSamlIdentity);
    }
}

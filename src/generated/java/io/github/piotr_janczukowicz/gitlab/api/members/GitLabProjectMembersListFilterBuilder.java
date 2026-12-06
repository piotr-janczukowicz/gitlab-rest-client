package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMembersListFilterBuilder {

    private String query;
    private List<Long> userIds;
    private List<Integer> skipUsers;
    private Boolean showSeatInfo;
    private Boolean withSamlIdentity;

    private GitLabProjectMembersListFilterBuilder() {}

    public static GitLabProjectMembersListFilterBuilder builder() {
        return new GitLabProjectMembersListFilterBuilder();
    }

    public static GitLabProjectMembersListFilterBuilder builder(final GitLabProjectMembersListFilter from) {
        return new GitLabProjectMembersListFilterBuilder()
                .query(from.query())
                .userIds(from.userIds())
                .skipUsers(from.skipUsers())
                .showSeatInfo(from.showSeatInfo())
                .withSamlIdentity(from.withSamlIdentity());
    }

    public GitLabProjectMembersListFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabProjectMembersListFilterBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectMembersListFilterBuilder skipUsers(final List<Integer> skipUsers) {
        this.skipUsers = skipUsers;
        return this;
    }

    public GitLabProjectMembersListFilterBuilder showSeatInfo(final Boolean showSeatInfo) {
        this.showSeatInfo = showSeatInfo;
        return this;
    }

    public GitLabProjectMembersListFilterBuilder withSamlIdentity(final Boolean withSamlIdentity) {
        this.withSamlIdentity = withSamlIdentity;
        return this;
    }

    public GitLabProjectMembersListFilter build() {
        return new GitLabProjectMembersListFilter(query, userIds, skipUsers, showSeatInfo, withSamlIdentity);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupMembersListAllFilterBuilder {

    private String query;
    private List<Long> userIds;
    private Boolean showSeatInfo;
    private GitLabGroupMembersListAllState state;

    private GitLabGroupMembersListAllFilterBuilder() {}

    public static GitLabGroupMembersListAllFilterBuilder builder() {
        return new GitLabGroupMembersListAllFilterBuilder();
    }

    public static GitLabGroupMembersListAllFilterBuilder builder(final GitLabGroupMembersListAllFilter from) {
        return new GitLabGroupMembersListAllFilterBuilder()
                .query(from.query())
                .userIds(from.userIds())
                .showSeatInfo(from.showSeatInfo())
                .state(from.state());
    }

    public GitLabGroupMembersListAllFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabGroupMembersListAllFilterBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabGroupMembersListAllFilterBuilder showSeatInfo(final Boolean showSeatInfo) {
        this.showSeatInfo = showSeatInfo;
        return this;
    }

    public GitLabGroupMembersListAllFilterBuilder state(final GitLabGroupMembersListAllState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupMembersListAllFilter build() {
        return new GitLabGroupMembersListAllFilter(query, userIds, showSeatInfo, state);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMembersListAllFilterBuilder {

    private String query;
    private List<Long> userIds;
    private Boolean showSeatInfo;
    private GitLabProjectMembersListAllState state;

    private GitLabProjectMembersListAllFilterBuilder() {}

    public static GitLabProjectMembersListAllFilterBuilder builder() {
        return new GitLabProjectMembersListAllFilterBuilder();
    }

    public static GitLabProjectMembersListAllFilterBuilder builder(final GitLabProjectMembersListAllFilter from) {
        return new GitLabProjectMembersListAllFilterBuilder()
                .query(from.query())
                .userIds(from.userIds())
                .showSeatInfo(from.showSeatInfo())
                .state(from.state());
    }

    public GitLabProjectMembersListAllFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabProjectMembersListAllFilterBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectMembersListAllFilterBuilder showSeatInfo(final Boolean showSeatInfo) {
        this.showSeatInfo = showSeatInfo;
        return this;
    }

    public GitLabProjectMembersListAllFilterBuilder state(final GitLabProjectMembersListAllState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectMembersListAllFilter build() {
        return new GitLabProjectMembersListAllFilter(query, userIds, showSeatInfo, state);
    }
}

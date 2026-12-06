package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectListUsersFilterBuilder {

    private String search;
    private List<Integer> skipUsers;

    private GitLabProjectListUsersFilterBuilder() {}

    public static GitLabProjectListUsersFilterBuilder builder() {
        return new GitLabProjectListUsersFilterBuilder();
    }

    public static GitLabProjectListUsersFilterBuilder builder(final GitLabProjectListUsersFilter from) {
        return new GitLabProjectListUsersFilterBuilder()
                .search(from.search())
                .skipUsers(from.skipUsers());
    }

    public GitLabProjectListUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListUsersFilterBuilder skipUsers(final List<Integer> skipUsers) {
        this.skipUsers = skipUsers;
        return this;
    }

    public GitLabProjectListUsersFilter build() {
        return new GitLabProjectListUsersFilter(search, skipUsers);
    }
}

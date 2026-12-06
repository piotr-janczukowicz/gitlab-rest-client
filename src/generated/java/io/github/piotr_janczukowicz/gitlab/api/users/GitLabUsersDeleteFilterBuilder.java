package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersDeleteFilterBuilder {

    private Boolean hardDelete;

    private GitLabUsersDeleteFilterBuilder() {}

    public static GitLabUsersDeleteFilterBuilder builder() {
        return new GitLabUsersDeleteFilterBuilder();
    }

    public static GitLabUsersDeleteFilterBuilder builder(final GitLabUsersDeleteFilter from) {
        return new GitLabUsersDeleteFilterBuilder()
                .hardDelete(from.hardDelete());
    }

    public GitLabUsersDeleteFilterBuilder hardDelete(final Boolean hardDelete) {
        this.hardDelete = hardDelete;
        return this;
    }

    public GitLabUsersDeleteFilter build() {
        return new GitLabUsersDeleteFilter(hardDelete);
    }
}

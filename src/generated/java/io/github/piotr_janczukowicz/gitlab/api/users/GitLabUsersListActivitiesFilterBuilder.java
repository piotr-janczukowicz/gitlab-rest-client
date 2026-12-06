package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUsersListActivitiesFilterBuilder {

    private Instant from;

    private GitLabUsersListActivitiesFilterBuilder() {}

    public static GitLabUsersListActivitiesFilterBuilder builder() {
        return new GitLabUsersListActivitiesFilterBuilder();
    }

    public static GitLabUsersListActivitiesFilterBuilder builder(final GitLabUsersListActivitiesFilter source) {
        return new GitLabUsersListActivitiesFilterBuilder()
                .from(source.from());
    }

    public GitLabUsersListActivitiesFilterBuilder from(final Instant from) {
        this.from = from;
        return this;
    }

    public GitLabUsersListActivitiesFilter build() {
        return new GitLabUsersListActivitiesFilter(from);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAccessBuilder {

    private Integer accessLevel;
    private Integer notificationLevel;

    private GitLabProjectAccessBuilder() {}

    public static GitLabProjectAccessBuilder builder() {
        return new GitLabProjectAccessBuilder();
    }

    public static GitLabProjectAccessBuilder builder(final GitLabProjectAccess from) {
        return new GitLabProjectAccessBuilder()
                .accessLevel(from.accessLevel())
                .notificationLevel(from.notificationLevel());
    }

    public GitLabProjectAccessBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectAccessBuilder notificationLevel(final Integer notificationLevel) {
        this.notificationLevel = notificationLevel;
        return this;
    }

    public GitLabProjectAccess build() {
        return new GitLabProjectAccess(accessLevel, notificationLevel);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAccessBuilder {

    private Integer accessLevel;
    private Integer notificationLevel;

    private GitLabGroupAccessBuilder() {}

    public static GitLabGroupAccessBuilder builder() {
        return new GitLabGroupAccessBuilder();
    }

    public static GitLabGroupAccessBuilder builder(final GitLabGroupAccess from) {
        return new GitLabGroupAccessBuilder()
                .accessLevel(from.accessLevel())
                .notificationLevel(from.notificationLevel());
    }

    public GitLabGroupAccessBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupAccessBuilder notificationLevel(final Integer notificationLevel) {
        this.notificationLevel = notificationLevel;
        return this;
    }

    public GitLabGroupAccess build() {
        return new GitLabGroupAccess(accessLevel, notificationLevel);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersGetFilterBuilder {

    private Boolean includeProjects;

    private GitLabInstanceRunnersGetFilterBuilder() {}

    public static GitLabInstanceRunnersGetFilterBuilder builder() {
        return new GitLabInstanceRunnersGetFilterBuilder();
    }

    public static GitLabInstanceRunnersGetFilterBuilder builder(final GitLabInstanceRunnersGetFilter from) {
        return new GitLabInstanceRunnersGetFilterBuilder()
                .includeProjects(from.includeProjects());
    }

    public GitLabInstanceRunnersGetFilterBuilder includeProjects(final Boolean includeProjects) {
        this.includeProjects = includeProjects;
        return this;
    }

    public GitLabInstanceRunnersGetFilter build() {
        return new GitLabInstanceRunnersGetFilter(includeProjects);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiAllowedAgentsUserBuilder {

    private Long id;
    private String username;
    private List<String> rolesInProject;

    private GitLabCiAllowedAgentsUserBuilder() {}

    public static GitLabCiAllowedAgentsUserBuilder builder() {
        return new GitLabCiAllowedAgentsUserBuilder();
    }

    public static GitLabCiAllowedAgentsUserBuilder builder(final GitLabCiAllowedAgentsUser from) {
        return new GitLabCiAllowedAgentsUserBuilder()
                .id(from.id())
                .username(from.username())
                .rolesInProject(from.rolesInProject());
    }

    public GitLabCiAllowedAgentsUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiAllowedAgentsUserBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabCiAllowedAgentsUserBuilder rolesInProject(final List<String> rolesInProject) {
        this.rolesInProject = rolesInProject;
        return this;
    }

    public GitLabCiAllowedAgentsUser build() {
        return new GitLabCiAllowedAgentsUser(id, username, rolesInProject);
    }
}

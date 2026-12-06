package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiAllowedAgentsProjectBuilder {

    private Long id;
    private List<GitLabCiAllowedAgentsProjectGroup> groups;

    private GitLabCiAllowedAgentsProjectBuilder() {}

    public static GitLabCiAllowedAgentsProjectBuilder builder() {
        return new GitLabCiAllowedAgentsProjectBuilder();
    }

    public static GitLabCiAllowedAgentsProjectBuilder builder(final GitLabCiAllowedAgentsProject from) {
        return new GitLabCiAllowedAgentsProjectBuilder()
                .id(from.id())
                .groups(from.groups());
    }

    public GitLabCiAllowedAgentsProjectBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiAllowedAgentsProjectBuilder groups(final List<GitLabCiAllowedAgentsProjectGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabCiAllowedAgentsProject build() {
        return new GitLabCiAllowedAgentsProject(id, groups);
    }
}

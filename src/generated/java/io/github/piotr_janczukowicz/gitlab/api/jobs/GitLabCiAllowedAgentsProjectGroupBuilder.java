package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiAllowedAgentsProjectGroupBuilder {

    private Long id;

    private GitLabCiAllowedAgentsProjectGroupBuilder() {}

    public static GitLabCiAllowedAgentsProjectGroupBuilder builder() {
        return new GitLabCiAllowedAgentsProjectGroupBuilder();
    }

    public static GitLabCiAllowedAgentsProjectGroupBuilder builder(final GitLabCiAllowedAgentsProjectGroup from) {
        return new GitLabCiAllowedAgentsProjectGroupBuilder()
                .id(from.id());
    }

    public GitLabCiAllowedAgentsProjectGroupBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiAllowedAgentsProjectGroup build() {
        return new GitLabCiAllowedAgentsProjectGroup(id);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiAllowedAgentsJobBuilder {

    private Long id;

    private GitLabCiAllowedAgentsJobBuilder() {}

    public static GitLabCiAllowedAgentsJobBuilder builder() {
        return new GitLabCiAllowedAgentsJobBuilder();
    }

    public static GitLabCiAllowedAgentsJobBuilder builder(final GitLabCiAllowedAgentsJob from) {
        return new GitLabCiAllowedAgentsJobBuilder()
                .id(from.id());
    }

    public GitLabCiAllowedAgentsJobBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiAllowedAgentsJob build() {
        return new GitLabCiAllowedAgentsJob(id);
    }
}

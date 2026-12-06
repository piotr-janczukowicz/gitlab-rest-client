package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiAllowedAgentsEnvironmentBuilder {

    private String tier;
    private String slug;

    private GitLabCiAllowedAgentsEnvironmentBuilder() {}

    public static GitLabCiAllowedAgentsEnvironmentBuilder builder() {
        return new GitLabCiAllowedAgentsEnvironmentBuilder();
    }

    public static GitLabCiAllowedAgentsEnvironmentBuilder builder(final GitLabCiAllowedAgentsEnvironment from) {
        return new GitLabCiAllowedAgentsEnvironmentBuilder()
                .tier(from.tier())
                .slug(from.slug());
    }

    public GitLabCiAllowedAgentsEnvironmentBuilder tier(final String tier) {
        this.tier = tier;
        return this;
    }

    public GitLabCiAllowedAgentsEnvironmentBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitLabCiAllowedAgentsEnvironment build() {
        return new GitLabCiAllowedAgentsEnvironment(tier, slug);
    }
}

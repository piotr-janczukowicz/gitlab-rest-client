package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiAllowedAgentsBuilder {

    private List<GitLabClusterAgentsAuthorizationsCiAccess> allowedAgents;
    private GitLabCiAllowedAgentsJob job;
    private GitLabCiAllowedAgentsPipeline pipeline;
    private GitLabCiAllowedAgentsProject project;
    private GitLabCiAllowedAgentsUser user;
    private GitLabCiAllowedAgentsEnvironment environment;

    private GitLabCiAllowedAgentsBuilder() {}

    public static GitLabCiAllowedAgentsBuilder builder() {
        return new GitLabCiAllowedAgentsBuilder();
    }

    public static GitLabCiAllowedAgentsBuilder builder(final GitLabCiAllowedAgents from) {
        return new GitLabCiAllowedAgentsBuilder()
                .allowedAgents(from.allowedAgents())
                .job(from.job())
                .pipeline(from.pipeline())
                .project(from.project())
                .user(from.user())
                .environment(from.environment());
    }

    public GitLabCiAllowedAgentsBuilder allowedAgents(final List<GitLabClusterAgentsAuthorizationsCiAccess> allowedAgents) {
        this.allowedAgents = allowedAgents;
        return this;
    }

    public GitLabCiAllowedAgentsBuilder job(final GitLabCiAllowedAgentsJob job) {
        this.job = job;
        return this;
    }

    public GitLabCiAllowedAgentsBuilder pipeline(final GitLabCiAllowedAgentsPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabCiAllowedAgentsBuilder project(final GitLabCiAllowedAgentsProject project) {
        this.project = project;
        return this;
    }

    public GitLabCiAllowedAgentsBuilder user(final GitLabCiAllowedAgentsUser user) {
        this.user = user;
        return this;
    }

    public GitLabCiAllowedAgentsBuilder environment(final GitLabCiAllowedAgentsEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabCiAllowedAgents build() {
        return new GitLabCiAllowedAgents(allowedAgents, job, pipeline, project, user, environment);
    }
}

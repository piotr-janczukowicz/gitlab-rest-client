package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCiJobRequestResponseBuilder {

    private Long id;
    private String token;
    private String jobScopedRunnerToken;
    private Boolean allowGitFetch;
    private GitLabCiJobRequestJobInfo jobInfo;
    private GitLabCiJobRequestGitInfo gitInfo;
    private GitLabCiJobRequestRunnerInfo runnerInfo;
    private List<Map<String, Object>> inputs;
    private List<Map<String, Object>> variables;
    private List<GitLabCiJobRequestStep> steps;
    private List<GitLabCiJobRequestHook> hooks;
    private GitLabCiJobRequestImage image;
    private List<GitLabCiJobRequestService> services;
    private List<GitLabCiJobRequestArtifacts> artifacts;
    private List<GitLabCiJobRequestCache> cache;
    private List<GitLabCiJobRequestCredentials> credentials;
    private String features;
    private List<GitLabCiJobRequestDependency> dependencies;
    private String run;
    private String suspendOptions;
    private String secrets;
    private String policyOptions;

    private GitLabCiJobRequestResponseBuilder() {}

    public static GitLabCiJobRequestResponseBuilder builder() {
        return new GitLabCiJobRequestResponseBuilder();
    }

    public static GitLabCiJobRequestResponseBuilder builder(final GitLabCiJobRequestResponse from) {
        return new GitLabCiJobRequestResponseBuilder()
                .id(from.id())
                .token(from.token())
                .jobScopedRunnerToken(from.jobScopedRunnerToken())
                .allowGitFetch(from.allowGitFetch())
                .jobInfo(from.jobInfo())
                .gitInfo(from.gitInfo())
                .runnerInfo(from.runnerInfo())
                .inputs(from.inputs())
                .variables(from.variables())
                .steps(from.steps())
                .hooks(from.hooks())
                .image(from.image())
                .services(from.services())
                .artifacts(from.artifacts())
                .cache(from.cache())
                .credentials(from.credentials())
                .features(from.features())
                .dependencies(from.dependencies())
                .run(from.run())
                .suspendOptions(from.suspendOptions())
                .secrets(from.secrets())
                .policyOptions(from.policyOptions());
    }

    public GitLabCiJobRequestResponseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder jobScopedRunnerToken(final String jobScopedRunnerToken) {
        this.jobScopedRunnerToken = jobScopedRunnerToken;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder allowGitFetch(final Boolean allowGitFetch) {
        this.allowGitFetch = allowGitFetch;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder jobInfo(final GitLabCiJobRequestJobInfo jobInfo) {
        this.jobInfo = jobInfo;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder gitInfo(final GitLabCiJobRequestGitInfo gitInfo) {
        this.gitInfo = gitInfo;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder runnerInfo(final GitLabCiJobRequestRunnerInfo runnerInfo) {
        this.runnerInfo = runnerInfo;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder inputs(final List<Map<String, Object>> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder variables(final List<Map<String, Object>> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder steps(final List<GitLabCiJobRequestStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder hooks(final List<GitLabCiJobRequestHook> hooks) {
        this.hooks = hooks;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder image(final GitLabCiJobRequestImage image) {
        this.image = image;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder services(final List<GitLabCiJobRequestService> services) {
        this.services = services;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder artifacts(final List<GitLabCiJobRequestArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder cache(final List<GitLabCiJobRequestCache> cache) {
        this.cache = cache;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder credentials(final List<GitLabCiJobRequestCredentials> credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder dependencies(final List<GitLabCiJobRequestDependency> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder run(final String run) {
        this.run = run;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder suspendOptions(final String suspendOptions) {
        this.suspendOptions = suspendOptions;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder secrets(final String secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitLabCiJobRequestResponseBuilder policyOptions(final String policyOptions) {
        this.policyOptions = policyOptions;
        return this;
    }

    public GitLabCiJobRequestResponse build() {
        return new GitLabCiJobRequestResponse(id, token, jobScopedRunnerToken, allowGitFetch, jobInfo, gitInfo, runnerInfo, inputs, variables, steps, hooks, image, services, artifacts, cache, credentials, features, dependencies, run, suspendOptions, secrets, policyOptions);
    }
}

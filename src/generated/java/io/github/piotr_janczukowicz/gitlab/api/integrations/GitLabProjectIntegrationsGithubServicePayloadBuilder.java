package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGithubServicePayloadBuilder {

    private String token;
    private String repositoryUrl;
    private Boolean staticContext;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGithubServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsGithubServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsGithubServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsGithubServicePayloadBuilder builder(final GitLabProjectIntegrationsGithubServicePayload from) {
        return new GitLabProjectIntegrationsGithubServicePayloadBuilder()
                .token(from.token())
                .repositoryUrl(from.repositoryUrl())
                .staticContext(from.staticContext())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGithubServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsGithubServicePayloadBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitLabProjectIntegrationsGithubServicePayloadBuilder staticContext(final Boolean staticContext) {
        this.staticContext = staticContext;
        return this;
    }

    public GitLabProjectIntegrationsGithubServicePayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsGithubServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGithubServicePayload build() {
        return new GitLabProjectIntegrationsGithubServicePayload(token, repositoryUrl, staticContext, pipelineEvents, useInheritedSettings);
    }
}

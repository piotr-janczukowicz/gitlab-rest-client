package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGithubPayloadBuilder {

    private String token;
    private String repositoryUrl;
    private Boolean staticContext;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGithubPayloadBuilder() {}

    public static GitLabProjectIntegrationsGithubPayloadBuilder builder() {
        return new GitLabProjectIntegrationsGithubPayloadBuilder();
    }

    public static GitLabProjectIntegrationsGithubPayloadBuilder builder(final GitLabProjectIntegrationsGithubPayload from) {
        return new GitLabProjectIntegrationsGithubPayloadBuilder()
                .token(from.token())
                .repositoryUrl(from.repositoryUrl())
                .staticContext(from.staticContext())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGithubPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsGithubPayloadBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitLabProjectIntegrationsGithubPayloadBuilder staticContext(final Boolean staticContext) {
        this.staticContext = staticContext;
        return this;
    }

    public GitLabProjectIntegrationsGithubPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabProjectIntegrationsGithubPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGithubPayload build() {
        return new GitLabProjectIntegrationsGithubPayload(token, repositoryUrl, staticContext, pipelineEvents, useInheritedSettings);
    }
}

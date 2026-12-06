package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsGithubPayloadBuilder {

    private String token;
    private String repositoryUrl;
    private Boolean staticContext;
    private Boolean pipelineEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsGithubPayloadBuilder() {}

    public static GitLabGroupIntegrationsGithubPayloadBuilder builder() {
        return new GitLabGroupIntegrationsGithubPayloadBuilder();
    }

    public static GitLabGroupIntegrationsGithubPayloadBuilder builder(final GitLabGroupIntegrationsGithubPayload from) {
        return new GitLabGroupIntegrationsGithubPayloadBuilder()
                .token(from.token())
                .repositoryUrl(from.repositoryUrl())
                .staticContext(from.staticContext())
                .pipelineEvents(from.pipelineEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsGithubPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsGithubPayloadBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitLabGroupIntegrationsGithubPayloadBuilder staticContext(final Boolean staticContext) {
        this.staticContext = staticContext;
        return this;
    }

    public GitLabGroupIntegrationsGithubPayloadBuilder pipelineEvents(final Boolean pipelineEvents) {
        this.pipelineEvents = pipelineEvents;
        return this;
    }

    public GitLabGroupIntegrationsGithubPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsGithubPayload build() {
        return new GitLabGroupIntegrationsGithubPayload(token, repositoryUrl, staticContext, pipelineEvents, useInheritedSettings);
    }
}

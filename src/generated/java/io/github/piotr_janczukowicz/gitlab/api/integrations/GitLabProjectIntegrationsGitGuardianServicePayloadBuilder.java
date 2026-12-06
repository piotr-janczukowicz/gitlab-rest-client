package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGitGuardianServicePayloadBuilder {

    private String apiUrl;
    private String token;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGitGuardianServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsGitGuardianServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsGitGuardianServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsGitGuardianServicePayloadBuilder builder(final GitLabProjectIntegrationsGitGuardianServicePayload from) {
        return new GitLabProjectIntegrationsGitGuardianServicePayloadBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGitGuardianServicePayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianServicePayload build() {
        return new GitLabProjectIntegrationsGitGuardianServicePayload(apiUrl, token, useInheritedSettings);
    }
}

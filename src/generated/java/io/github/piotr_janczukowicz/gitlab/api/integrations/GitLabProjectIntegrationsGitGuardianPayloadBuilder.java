package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGitGuardianPayloadBuilder {

    private String apiUrl;
    private String token;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGitGuardianPayloadBuilder() {}

    public static GitLabProjectIntegrationsGitGuardianPayloadBuilder builder() {
        return new GitLabProjectIntegrationsGitGuardianPayloadBuilder();
    }

    public static GitLabProjectIntegrationsGitGuardianPayloadBuilder builder(final GitLabProjectIntegrationsGitGuardianPayload from) {
        return new GitLabProjectIntegrationsGitGuardianPayloadBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGitGuardianPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGitGuardianPayload build() {
        return new GitLabProjectIntegrationsGitGuardianPayload(apiUrl, token, useInheritedSettings);
    }
}

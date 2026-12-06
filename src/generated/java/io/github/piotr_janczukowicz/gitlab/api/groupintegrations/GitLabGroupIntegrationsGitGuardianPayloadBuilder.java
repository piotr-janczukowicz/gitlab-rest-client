package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsGitGuardianPayloadBuilder {

    private String apiUrl;
    private String token;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsGitGuardianPayloadBuilder() {}

    public static GitLabGroupIntegrationsGitGuardianPayloadBuilder builder() {
        return new GitLabGroupIntegrationsGitGuardianPayloadBuilder();
    }

    public static GitLabGroupIntegrationsGitGuardianPayloadBuilder builder(final GitLabGroupIntegrationsGitGuardianPayload from) {
        return new GitLabGroupIntegrationsGitGuardianPayloadBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsGitGuardianPayloadBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupIntegrationsGitGuardianPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsGitGuardianPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsGitGuardianPayload build() {
        return new GitLabGroupIntegrationsGitGuardianPayload(apiUrl, token, useInheritedSettings);
    }
}

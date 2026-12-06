package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder {

    private String token;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder builder(final GitLabProjectIntegrationsMattermostSlashCommandsServicePayload from) {
        return new GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder()
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsServicePayload build() {
        return new GitLabProjectIntegrationsMattermostSlashCommandsServicePayload(token, useInheritedSettings);
    }
}

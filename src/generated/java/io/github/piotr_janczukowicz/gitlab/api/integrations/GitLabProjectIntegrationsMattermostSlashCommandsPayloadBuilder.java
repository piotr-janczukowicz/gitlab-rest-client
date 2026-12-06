package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder {

    private String token;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder() {}

    public static GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder builder() {
        return new GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder();
    }

    public static GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder builder(final GitLabProjectIntegrationsMattermostSlashCommandsPayload from) {
        return new GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder()
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMattermostSlashCommandsPayload build() {
        return new GitLabProjectIntegrationsMattermostSlashCommandsPayload(token, useInheritedSettings);
    }
}

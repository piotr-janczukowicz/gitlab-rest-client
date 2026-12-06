package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder {

    private String token;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder() {}

    public static GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder builder() {
        return new GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder();
    }

    public static GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder builder(final GitLabGroupIntegrationsMattermostSlashCommandsPayload from) {
        return new GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder()
                .token(from.token())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsMattermostSlashCommandsPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsMattermostSlashCommandsPayload build() {
        return new GitLabGroupIntegrationsMattermostSlashCommandsPayload(token, useInheritedSettings);
    }
}

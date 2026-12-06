package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder {

    private String token;

    private GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder() {}

    public static GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder builder() {
        return new GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder();
    }

    public static GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder builder(final GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload from) {
        return new GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder()
                .token(from.token());
    }

    public GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload build() {
        return new GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload(token);
    }
}

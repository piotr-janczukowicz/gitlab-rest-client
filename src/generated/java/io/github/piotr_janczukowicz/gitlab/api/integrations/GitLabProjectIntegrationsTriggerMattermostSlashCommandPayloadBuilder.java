package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder {

    private String token;

    private GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder() {}

    public static GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder builder() {
        return new GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder();
    }

    public static GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder builder(final GitLabProjectIntegrationsTriggerMattermostSlashCommandPayload from) {
        return new GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder()
                .token(from.token());
    }

    public GitLabProjectIntegrationsTriggerMattermostSlashCommandPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsTriggerMattermostSlashCommandPayload build() {
        return new GitLabProjectIntegrationsTriggerMattermostSlashCommandPayload(token);
    }
}

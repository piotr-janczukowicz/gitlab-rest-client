package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsTriggerSlackPayloadBuilder {

    private String text;

    private GitLabProjectIntegrationsTriggerSlackPayloadBuilder() {}

    public static GitLabProjectIntegrationsTriggerSlackPayloadBuilder builder() {
        return new GitLabProjectIntegrationsTriggerSlackPayloadBuilder();
    }

    public static GitLabProjectIntegrationsTriggerSlackPayloadBuilder builder(final GitLabProjectIntegrationsTriggerSlackPayload from) {
        return new GitLabProjectIntegrationsTriggerSlackPayloadBuilder()
                .text(from.text());
    }

    public GitLabProjectIntegrationsTriggerSlackPayloadBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitLabProjectIntegrationsTriggerSlackPayload build() {
        return new GitLabProjectIntegrationsTriggerSlackPayload(text);
    }
}

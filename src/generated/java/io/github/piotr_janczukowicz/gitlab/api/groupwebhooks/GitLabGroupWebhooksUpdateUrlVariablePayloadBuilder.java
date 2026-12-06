package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder {

    private String value;

    private GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder() {}

    public static GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder builder() {
        return new GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder();
    }

    public static GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder builder(final GitLabGroupWebhooksUpdateUrlVariablePayload from) {
        return new GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder()
                .value(from.value());
    }

    public GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksUpdateUrlVariablePayload build() {
        return new GitLabGroupWebhooksUpdateUrlVariablePayload(value);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder {

    private String value;

    private GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder() {}

    public static GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder builder() {
        return new GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder();
    }

    public static GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder builder(final GitLabProjectWebhooksUpdateUrlVariablePayload from) {
        return new GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder()
                .value(from.value());
    }

    public GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksUpdateUrlVariablePayload build() {
        return new GitLabProjectWebhooksUpdateUrlVariablePayload(value);
    }
}

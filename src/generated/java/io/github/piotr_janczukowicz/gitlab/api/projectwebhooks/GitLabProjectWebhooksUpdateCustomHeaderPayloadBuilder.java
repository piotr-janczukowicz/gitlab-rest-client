package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder {

    private String value;

    private GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder() {}

    public static GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder builder() {
        return new GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder();
    }

    public static GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder builder(final GitLabProjectWebhooksUpdateCustomHeaderPayload from) {
        return new GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder()
                .value(from.value());
    }

    public GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksUpdateCustomHeaderPayload build() {
        return new GitLabProjectWebhooksUpdateCustomHeaderPayload(value);
    }
}

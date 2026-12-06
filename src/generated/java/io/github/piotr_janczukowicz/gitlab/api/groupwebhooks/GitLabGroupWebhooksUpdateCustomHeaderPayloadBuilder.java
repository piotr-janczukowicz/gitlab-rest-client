package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder {

    private String value;

    private GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder() {}

    public static GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder builder() {
        return new GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder();
    }

    public static GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder builder(final GitLabGroupWebhooksUpdateCustomHeaderPayload from) {
        return new GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder()
                .value(from.value());
    }

    public GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksUpdateCustomHeaderPayload build() {
        return new GitLabGroupWebhooksUpdateCustomHeaderPayload(value);
    }
}

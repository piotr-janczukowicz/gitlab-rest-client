package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksUpdateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabProjectWebhooksUpdateCustomHeaderBuilder() {}

    public static GitLabProjectWebhooksUpdateCustomHeaderBuilder builder() {
        return new GitLabProjectWebhooksUpdateCustomHeaderBuilder();
    }

    public static GitLabProjectWebhooksUpdateCustomHeaderBuilder builder(final GitLabProjectWebhooksUpdateCustomHeader from) {
        return new GitLabProjectWebhooksUpdateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectWebhooksUpdateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectWebhooksUpdateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksUpdateCustomHeader build() {
        return new GitLabProjectWebhooksUpdateCustomHeader(key, value);
    }
}

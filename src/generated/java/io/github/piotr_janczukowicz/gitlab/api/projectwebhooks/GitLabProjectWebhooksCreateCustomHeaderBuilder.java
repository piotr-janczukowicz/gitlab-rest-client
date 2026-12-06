package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksCreateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabProjectWebhooksCreateCustomHeaderBuilder() {}

    public static GitLabProjectWebhooksCreateCustomHeaderBuilder builder() {
        return new GitLabProjectWebhooksCreateCustomHeaderBuilder();
    }

    public static GitLabProjectWebhooksCreateCustomHeaderBuilder builder(final GitLabProjectWebhooksCreateCustomHeader from) {
        return new GitLabProjectWebhooksCreateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectWebhooksCreateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectWebhooksCreateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksCreateCustomHeader build() {
        return new GitLabProjectWebhooksCreateCustomHeader(key, value);
    }
}

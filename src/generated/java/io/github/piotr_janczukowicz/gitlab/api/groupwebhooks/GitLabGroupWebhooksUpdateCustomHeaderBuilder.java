package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksUpdateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabGroupWebhooksUpdateCustomHeaderBuilder() {}

    public static GitLabGroupWebhooksUpdateCustomHeaderBuilder builder() {
        return new GitLabGroupWebhooksUpdateCustomHeaderBuilder();
    }

    public static GitLabGroupWebhooksUpdateCustomHeaderBuilder builder(final GitLabGroupWebhooksUpdateCustomHeader from) {
        return new GitLabGroupWebhooksUpdateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabGroupWebhooksUpdateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupWebhooksUpdateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksUpdateCustomHeader build() {
        return new GitLabGroupWebhooksUpdateCustomHeader(key, value);
    }
}

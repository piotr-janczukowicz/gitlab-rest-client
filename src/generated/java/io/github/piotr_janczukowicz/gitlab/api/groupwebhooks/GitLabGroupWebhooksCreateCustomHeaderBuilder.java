package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksCreateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabGroupWebhooksCreateCustomHeaderBuilder() {}

    public static GitLabGroupWebhooksCreateCustomHeaderBuilder builder() {
        return new GitLabGroupWebhooksCreateCustomHeaderBuilder();
    }

    public static GitLabGroupWebhooksCreateCustomHeaderBuilder builder(final GitLabGroupWebhooksCreateCustomHeader from) {
        return new GitLabGroupWebhooksCreateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabGroupWebhooksCreateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupWebhooksCreateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksCreateCustomHeader build() {
        return new GitLabGroupWebhooksCreateCustomHeader(key, value);
    }
}

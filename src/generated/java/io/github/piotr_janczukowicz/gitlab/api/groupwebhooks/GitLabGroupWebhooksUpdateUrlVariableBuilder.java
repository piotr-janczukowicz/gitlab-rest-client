package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksUpdateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabGroupWebhooksUpdateUrlVariableBuilder() {}

    public static GitLabGroupWebhooksUpdateUrlVariableBuilder builder() {
        return new GitLabGroupWebhooksUpdateUrlVariableBuilder();
    }

    public static GitLabGroupWebhooksUpdateUrlVariableBuilder builder(final GitLabGroupWebhooksUpdateUrlVariable from) {
        return new GitLabGroupWebhooksUpdateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabGroupWebhooksUpdateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupWebhooksUpdateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksUpdateUrlVariable build() {
        return new GitLabGroupWebhooksUpdateUrlVariable(key, value);
    }
}

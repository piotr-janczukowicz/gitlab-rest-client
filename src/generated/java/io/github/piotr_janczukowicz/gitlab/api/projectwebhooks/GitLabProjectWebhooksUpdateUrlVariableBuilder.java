package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksUpdateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabProjectWebhooksUpdateUrlVariableBuilder() {}

    public static GitLabProjectWebhooksUpdateUrlVariableBuilder builder() {
        return new GitLabProjectWebhooksUpdateUrlVariableBuilder();
    }

    public static GitLabProjectWebhooksUpdateUrlVariableBuilder builder(final GitLabProjectWebhooksUpdateUrlVariable from) {
        return new GitLabProjectWebhooksUpdateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectWebhooksUpdateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectWebhooksUpdateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksUpdateUrlVariable build() {
        return new GitLabProjectWebhooksUpdateUrlVariable(key, value);
    }
}

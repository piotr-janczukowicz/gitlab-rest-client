package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWebhooksCreateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabProjectWebhooksCreateUrlVariableBuilder() {}

    public static GitLabProjectWebhooksCreateUrlVariableBuilder builder() {
        return new GitLabProjectWebhooksCreateUrlVariableBuilder();
    }

    public static GitLabProjectWebhooksCreateUrlVariableBuilder builder(final GitLabProjectWebhooksCreateUrlVariable from) {
        return new GitLabProjectWebhooksCreateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectWebhooksCreateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectWebhooksCreateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectWebhooksCreateUrlVariable build() {
        return new GitLabProjectWebhooksCreateUrlVariable(key, value);
    }
}

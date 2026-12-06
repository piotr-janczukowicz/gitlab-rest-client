package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWebhooksCreateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabGroupWebhooksCreateUrlVariableBuilder() {}

    public static GitLabGroupWebhooksCreateUrlVariableBuilder builder() {
        return new GitLabGroupWebhooksCreateUrlVariableBuilder();
    }

    public static GitLabGroupWebhooksCreateUrlVariableBuilder builder(final GitLabGroupWebhooksCreateUrlVariable from) {
        return new GitLabGroupWebhooksCreateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabGroupWebhooksCreateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupWebhooksCreateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupWebhooksCreateUrlVariable build() {
        return new GitLabGroupWebhooksCreateUrlVariable(key, value);
    }
}

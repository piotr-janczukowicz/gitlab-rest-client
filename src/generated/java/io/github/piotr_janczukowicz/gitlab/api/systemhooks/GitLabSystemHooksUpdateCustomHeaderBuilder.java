package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksUpdateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabSystemHooksUpdateCustomHeaderBuilder() {}

    public static GitLabSystemHooksUpdateCustomHeaderBuilder builder() {
        return new GitLabSystemHooksUpdateCustomHeaderBuilder();
    }

    public static GitLabSystemHooksUpdateCustomHeaderBuilder builder(final GitLabSystemHooksUpdateCustomHeader from) {
        return new GitLabSystemHooksUpdateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabSystemHooksUpdateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSystemHooksUpdateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksUpdateCustomHeader build() {
        return new GitLabSystemHooksUpdateCustomHeader(key, value);
    }
}

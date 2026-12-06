package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksCreateCustomHeaderBuilder {

    private String key;
    private String value;

    private GitLabSystemHooksCreateCustomHeaderBuilder() {}

    public static GitLabSystemHooksCreateCustomHeaderBuilder builder() {
        return new GitLabSystemHooksCreateCustomHeaderBuilder();
    }

    public static GitLabSystemHooksCreateCustomHeaderBuilder builder(final GitLabSystemHooksCreateCustomHeader from) {
        return new GitLabSystemHooksCreateCustomHeaderBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabSystemHooksCreateCustomHeaderBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSystemHooksCreateCustomHeaderBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksCreateCustomHeader build() {
        return new GitLabSystemHooksCreateCustomHeader(key, value);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksUpdateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabSystemHooksUpdateUrlVariableBuilder() {}

    public static GitLabSystemHooksUpdateUrlVariableBuilder builder() {
        return new GitLabSystemHooksUpdateUrlVariableBuilder();
    }

    public static GitLabSystemHooksUpdateUrlVariableBuilder builder(final GitLabSystemHooksUpdateUrlVariable from) {
        return new GitLabSystemHooksUpdateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabSystemHooksUpdateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSystemHooksUpdateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksUpdateUrlVariable build() {
        return new GitLabSystemHooksUpdateUrlVariable(key, value);
    }
}

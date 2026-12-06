package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksCreateUrlVariableBuilder {

    private String key;
    private String value;

    private GitLabSystemHooksCreateUrlVariableBuilder() {}

    public static GitLabSystemHooksCreateUrlVariableBuilder builder() {
        return new GitLabSystemHooksCreateUrlVariableBuilder();
    }

    public static GitLabSystemHooksCreateUrlVariableBuilder builder(final GitLabSystemHooksCreateUrlVariable from) {
        return new GitLabSystemHooksCreateUrlVariableBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabSystemHooksCreateUrlVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSystemHooksCreateUrlVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksCreateUrlVariable build() {
        return new GitLabSystemHooksCreateUrlVariable(key, value);
    }
}

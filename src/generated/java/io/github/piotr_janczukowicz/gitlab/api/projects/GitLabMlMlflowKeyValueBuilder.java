package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowKeyValueBuilder {

    private String key;
    private String value;

    private GitLabMlMlflowKeyValueBuilder() {}

    public static GitLabMlMlflowKeyValueBuilder builder() {
        return new GitLabMlMlflowKeyValueBuilder();
    }

    public static GitLabMlMlflowKeyValueBuilder builder(final GitLabMlMlflowKeyValue from) {
        return new GitLabMlMlflowKeyValueBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabMlMlflowKeyValueBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabMlMlflowKeyValueBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabMlMlflowKeyValue build() {
        return new GitLabMlMlflowKeyValue(key, value);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomAttributeBuilder {

    private String key;
    private String value;

    private GitLabCustomAttributeBuilder() {}

    public static GitLabCustomAttributeBuilder builder() {
        return new GitLabCustomAttributeBuilder();
    }

    public static GitLabCustomAttributeBuilder builder(final GitLabCustomAttribute from) {
        return new GitLabCustomAttributeBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabCustomAttributeBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabCustomAttributeBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabCustomAttribute build() {
        return new GitLabCustomAttribute(key, value);
    }
}

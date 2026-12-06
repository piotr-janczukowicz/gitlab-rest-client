package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBasicRefBuilder {

    private String type;
    private String name;

    private GitLabBasicRefBuilder() {}

    public static GitLabBasicRefBuilder builder() {
        return new GitLabBasicRefBuilder();
    }

    public static GitLabBasicRefBuilder builder(final GitLabBasicRef from) {
        return new GitLabBasicRefBuilder()
                .type(from.type())
                .name(from.name());
    }

    public GitLabBasicRefBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabBasicRefBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBasicRef build() {
        return new GitLabBasicRef(type, name);
    }
}

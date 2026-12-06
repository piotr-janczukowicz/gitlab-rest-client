package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiInputBuilder {

    private String name;
    private GitLabCiInputValue value;

    private GitLabCiInputBuilder() {}

    public static GitLabCiInputBuilder builder() {
        return new GitLabCiInputBuilder();
    }

    public static GitLabCiInputBuilder builder(final GitLabCiInput from) {
        return new GitLabCiInputBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitLabCiInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiInputBuilder value(final GitLabCiInputValue value) {
        this.value = value;
        return this;
    }

    public GitLabCiInput build() {
        return new GitLabCiInput(name, value);
    }
}

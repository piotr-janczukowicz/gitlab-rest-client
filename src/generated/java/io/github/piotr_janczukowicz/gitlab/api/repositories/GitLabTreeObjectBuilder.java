package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;

@Generated
public final class GitLabTreeObjectBuilder {

    private String id;
    private String name;
    private String type;
    private String path;
    private String mode;
    private GitLabCommit lastCommit;

    private GitLabTreeObjectBuilder() {}

    public static GitLabTreeObjectBuilder builder() {
        return new GitLabTreeObjectBuilder();
    }

    public static GitLabTreeObjectBuilder builder(final GitLabTreeObject from) {
        return new GitLabTreeObjectBuilder()
                .id(from.id())
                .name(from.name())
                .type(from.type())
                .path(from.path())
                .mode(from.mode())
                .lastCommit(from.lastCommit());
    }

    public GitLabTreeObjectBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTreeObjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTreeObjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabTreeObjectBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabTreeObjectBuilder mode(final String mode) {
        this.mode = mode;
        return this;
    }

    public GitLabTreeObjectBuilder lastCommit(final GitLabCommit lastCommit) {
        this.lastCommit = lastCommit;
        return this;
    }

    public GitLabTreeObject build() {
        return new GitLabTreeObject(id, name, type, path, mode, lastCommit);
    }
}

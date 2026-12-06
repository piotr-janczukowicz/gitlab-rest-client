package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerRegistryTagBuilder {

    private String name;
    private String path;
    private String location;

    private GitLabContainerRegistryTagBuilder() {}

    public static GitLabContainerRegistryTagBuilder builder() {
        return new GitLabContainerRegistryTagBuilder();
    }

    public static GitLabContainerRegistryTagBuilder builder(final GitLabContainerRegistryTag from) {
        return new GitLabContainerRegistryTagBuilder()
                .name(from.name())
                .path(from.path())
                .location(from.location());
    }

    public GitLabContainerRegistryTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerRegistryTagBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabContainerRegistryTagBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabContainerRegistryTag build() {
        return new GitLabContainerRegistryTag(name, path, location);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRegistryGetFilterBuilder {

    private Boolean tags;
    private Boolean tagsCount;
    private Boolean size;

    private GitLabProjectContainerRegistryGetFilterBuilder() {}

    public static GitLabProjectContainerRegistryGetFilterBuilder builder() {
        return new GitLabProjectContainerRegistryGetFilterBuilder();
    }

    public static GitLabProjectContainerRegistryGetFilterBuilder builder(final GitLabProjectContainerRegistryGetFilter from) {
        return new GitLabProjectContainerRegistryGetFilterBuilder()
                .tags(from.tags())
                .tagsCount(from.tagsCount())
                .size(from.size());
    }

    public GitLabProjectContainerRegistryGetFilterBuilder tags(final Boolean tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectContainerRegistryGetFilterBuilder tagsCount(final Boolean tagsCount) {
        this.tagsCount = tagsCount;
        return this;
    }

    public GitLabProjectContainerRegistryGetFilterBuilder size(final Boolean size) {
        this.size = size;
        return this;
    }

    public GitLabProjectContainerRegistryGetFilter build() {
        return new GitLabProjectContainerRegistryGetFilter(tags, tagsCount, size);
    }
}

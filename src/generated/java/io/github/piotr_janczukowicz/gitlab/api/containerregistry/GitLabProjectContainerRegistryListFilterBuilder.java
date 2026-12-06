package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectContainerRegistryListFilterBuilder {

    private Boolean tags;
    private Boolean tagsCount;

    private GitLabProjectContainerRegistryListFilterBuilder() {}

    public static GitLabProjectContainerRegistryListFilterBuilder builder() {
        return new GitLabProjectContainerRegistryListFilterBuilder();
    }

    public static GitLabProjectContainerRegistryListFilterBuilder builder(final GitLabProjectContainerRegistryListFilter from) {
        return new GitLabProjectContainerRegistryListFilterBuilder()
                .tags(from.tags())
                .tagsCount(from.tagsCount());
    }

    public GitLabProjectContainerRegistryListFilterBuilder tags(final Boolean tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectContainerRegistryListFilterBuilder tagsCount(final Boolean tagsCount) {
        this.tagsCount = tagsCount;
        return this;
    }

    public GitLabProjectContainerRegistryListFilter build() {
        return new GitLabProjectContainerRegistryListFilter(tags, tagsCount);
    }
}

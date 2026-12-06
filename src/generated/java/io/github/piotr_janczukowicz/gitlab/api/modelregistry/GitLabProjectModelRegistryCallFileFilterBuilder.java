package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectModelRegistryCallFileFilterBuilder {

    private GitLabProjectModelRegistryCallFileStatus status;

    private GitLabProjectModelRegistryCallFileFilterBuilder() {}

    public static GitLabProjectModelRegistryCallFileFilterBuilder builder() {
        return new GitLabProjectModelRegistryCallFileFilterBuilder();
    }

    public static GitLabProjectModelRegistryCallFileFilterBuilder builder(final GitLabProjectModelRegistryCallFileFilter from) {
        return new GitLabProjectModelRegistryCallFileFilterBuilder()
                .status(from.status());
    }

    public GitLabProjectModelRegistryCallFileFilterBuilder status(final GitLabProjectModelRegistryCallFileStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectModelRegistryCallFileFilter build() {
        return new GitLabProjectModelRegistryCallFileFilter(status);
    }
}

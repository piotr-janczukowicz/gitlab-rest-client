package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectModelRegistryCallFileByPathFilterBuilder {

    private GitLabProjectModelRegistryCallFileByPathStatus status;

    private GitLabProjectModelRegistryCallFileByPathFilterBuilder() {}

    public static GitLabProjectModelRegistryCallFileByPathFilterBuilder builder() {
        return new GitLabProjectModelRegistryCallFileByPathFilterBuilder();
    }

    public static GitLabProjectModelRegistryCallFileByPathFilterBuilder builder(final GitLabProjectModelRegistryCallFileByPathFilter from) {
        return new GitLabProjectModelRegistryCallFileByPathFilterBuilder()
                .status(from.status());
    }

    public GitLabProjectModelRegistryCallFileByPathFilterBuilder status(final GitLabProjectModelRegistryCallFileByPathStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectModelRegistryCallFileByPathFilter build() {
        return new GitLabProjectModelRegistryCallFileByPathFilter(status);
    }
}

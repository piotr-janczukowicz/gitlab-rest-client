package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesCallGenericFilterBuilder {

    private GitLabProjectPackagesCallGenericDownloadMode downloadMode;

    private GitLabProjectPackagesCallGenericFilterBuilder() {}

    public static GitLabProjectPackagesCallGenericFilterBuilder builder() {
        return new GitLabProjectPackagesCallGenericFilterBuilder();
    }

    public static GitLabProjectPackagesCallGenericFilterBuilder builder(final GitLabProjectPackagesCallGenericFilter from) {
        return new GitLabProjectPackagesCallGenericFilterBuilder()
                .downloadMode(from.downloadMode());
    }

    public GitLabProjectPackagesCallGenericFilterBuilder downloadMode(final GitLabProjectPackagesCallGenericDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabProjectPackagesCallGenericFilter build() {
        return new GitLabProjectPackagesCallGenericFilter(downloadMode);
    }
}

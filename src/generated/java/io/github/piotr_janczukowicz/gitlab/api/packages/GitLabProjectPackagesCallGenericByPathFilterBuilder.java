package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesCallGenericByPathFilterBuilder {

    private GitLabProjectPackagesCallGenericByPathDownloadMode downloadMode;

    private GitLabProjectPackagesCallGenericByPathFilterBuilder() {}

    public static GitLabProjectPackagesCallGenericByPathFilterBuilder builder() {
        return new GitLabProjectPackagesCallGenericByPathFilterBuilder();
    }

    public static GitLabProjectPackagesCallGenericByPathFilterBuilder builder(final GitLabProjectPackagesCallGenericByPathFilter from) {
        return new GitLabProjectPackagesCallGenericByPathFilterBuilder()
                .downloadMode(from.downloadMode());
    }

    public GitLabProjectPackagesCallGenericByPathFilterBuilder downloadMode(final GitLabProjectPackagesCallGenericByPathDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabProjectPackagesCallGenericByPathFilter build() {
        return new GitLabProjectPackagesCallGenericByPathFilter(downloadMode);
    }
}

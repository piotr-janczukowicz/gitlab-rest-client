package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder {

    private GitLabProjectPackagesGetPackageFilesDownloadMode downloadMode;

    private GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder() {}

    public static GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder builder() {
        return new GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder();
    }

    public static GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder builder(final GitLabProjectPackagesGetPackageFilesDownloadFilter from) {
        return new GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder()
                .downloadMode(from.downloadMode());
    }

    public GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder downloadMode(final GitLabProjectPackagesGetPackageFilesDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabProjectPackagesGetPackageFilesDownloadFilter build() {
        return new GitLabProjectPackagesGetPackageFilesDownloadFilter(downloadMode);
    }
}

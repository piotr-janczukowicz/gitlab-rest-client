package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPackageLinksBuilder {

    private String webPath;
    private String deleteApiPath;

    private GitLabPackageLinksBuilder() {}

    public static GitLabPackageLinksBuilder builder() {
        return new GitLabPackageLinksBuilder();
    }

    public static GitLabPackageLinksBuilder builder(final GitLabPackageLinks from) {
        return new GitLabPackageLinksBuilder()
                .webPath(from.webPath())
                .deleteApiPath(from.deleteApiPath());
    }

    public GitLabPackageLinksBuilder webPath(final String webPath) {
        this.webPath = webPath;
        return this;
    }

    public GitLabPackageLinksBuilder deleteApiPath(final String deleteApiPath) {
        this.deleteApiPath = deleteApiPath;
        return this;
    }

    public GitLabPackageLinks build() {
        return new GitLabPackageLinks(webPath, deleteApiPath);
    }
}

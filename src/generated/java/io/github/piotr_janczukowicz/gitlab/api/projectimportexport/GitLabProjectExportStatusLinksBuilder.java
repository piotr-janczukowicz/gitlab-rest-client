package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectExportStatusLinksBuilder {

    private String apiUrl;
    private String webUrl;

    private GitLabProjectExportStatusLinksBuilder() {}

    public static GitLabProjectExportStatusLinksBuilder builder() {
        return new GitLabProjectExportStatusLinksBuilder();
    }

    public static GitLabProjectExportStatusLinksBuilder builder(final GitLabProjectExportStatusLinks from) {
        return new GitLabProjectExportStatusLinksBuilder()
                .apiUrl(from.apiUrl())
                .webUrl(from.webUrl());
    }

    public GitLabProjectExportStatusLinksBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectExportStatusLinksBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabProjectExportStatusLinks build() {
        return new GitLabProjectExportStatusLinks(apiUrl, webUrl);
    }
}

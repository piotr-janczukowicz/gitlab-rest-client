package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsGetArtifactsFilterBuilder {

    private String token;
    private Boolean directDownload;
    private GitLabInstanceJobsGetArtifactsDownloadMode downloadMode;

    private GitLabInstanceJobsGetArtifactsFilterBuilder() {}

    public static GitLabInstanceJobsGetArtifactsFilterBuilder builder() {
        return new GitLabInstanceJobsGetArtifactsFilterBuilder();
    }

    public static GitLabInstanceJobsGetArtifactsFilterBuilder builder(final GitLabInstanceJobsGetArtifactsFilter from) {
        return new GitLabInstanceJobsGetArtifactsFilterBuilder()
                .token(from.token())
                .directDownload(from.directDownload())
                .downloadMode(from.downloadMode());
    }

    public GitLabInstanceJobsGetArtifactsFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsGetArtifactsFilterBuilder directDownload(final Boolean directDownload) {
        this.directDownload = directDownload;
        return this;
    }

    public GitLabInstanceJobsGetArtifactsFilterBuilder downloadMode(final GitLabInstanceJobsGetArtifactsDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabInstanceJobsGetArtifactsFilter build() {
        return new GitLabInstanceJobsGetArtifactsFilter(token, directDownload, downloadMode);
    }
}

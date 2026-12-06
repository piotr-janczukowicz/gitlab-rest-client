package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsArtifactsGetFilterBuilder {

    private GitLabProjectJobsArtifactsGetFileType fileType;
    private String jobToken;
    private GitLabProjectJobsArtifactsGetDownloadMode downloadMode;

    private GitLabProjectJobsArtifactsGetFilterBuilder() {}

    public static GitLabProjectJobsArtifactsGetFilterBuilder builder() {
        return new GitLabProjectJobsArtifactsGetFilterBuilder();
    }

    public static GitLabProjectJobsArtifactsGetFilterBuilder builder(final GitLabProjectJobsArtifactsGetFilter from) {
        return new GitLabProjectJobsArtifactsGetFilterBuilder()
                .fileType(from.fileType())
                .jobToken(from.jobToken())
                .downloadMode(from.downloadMode());
    }

    public GitLabProjectJobsArtifactsGetFilterBuilder fileType(final GitLabProjectJobsArtifactsGetFileType fileType) {
        this.fileType = fileType;
        return this;
    }

    public GitLabProjectJobsArtifactsGetFilterBuilder jobToken(final String jobToken) {
        this.jobToken = jobToken;
        return this;
    }

    public GitLabProjectJobsArtifactsGetFilterBuilder downloadMode(final GitLabProjectJobsArtifactsGetDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabProjectJobsArtifactsGetFilter build() {
        return new GitLabProjectJobsArtifactsGetFilter(fileType, jobToken, downloadMode);
    }
}

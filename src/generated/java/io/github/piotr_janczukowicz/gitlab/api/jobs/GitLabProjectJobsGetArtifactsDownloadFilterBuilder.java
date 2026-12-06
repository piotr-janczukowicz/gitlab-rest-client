package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsGetArtifactsDownloadFilterBuilder {

    private String job;
    private String jobToken;
    private Boolean searchRecentSuccessfulPipelines;
    private GitLabProjectJobsGetArtifactsDownloadMode downloadMode;

    private GitLabProjectJobsGetArtifactsDownloadFilterBuilder() {}

    public static GitLabProjectJobsGetArtifactsDownloadFilterBuilder builder() {
        return new GitLabProjectJobsGetArtifactsDownloadFilterBuilder();
    }

    public static GitLabProjectJobsGetArtifactsDownloadFilterBuilder builder(final GitLabProjectJobsGetArtifactsDownloadFilter from) {
        return new GitLabProjectJobsGetArtifactsDownloadFilterBuilder()
                .job(from.job())
                .jobToken(from.jobToken())
                .searchRecentSuccessfulPipelines(from.searchRecentSuccessfulPipelines())
                .downloadMode(from.downloadMode());
    }

    public GitLabProjectJobsGetArtifactsDownloadFilterBuilder job(final String job) {
        this.job = job;
        return this;
    }

    public GitLabProjectJobsGetArtifactsDownloadFilterBuilder jobToken(final String jobToken) {
        this.jobToken = jobToken;
        return this;
    }

    public GitLabProjectJobsGetArtifactsDownloadFilterBuilder searchRecentSuccessfulPipelines(final Boolean searchRecentSuccessfulPipelines) {
        this.searchRecentSuccessfulPipelines = searchRecentSuccessfulPipelines;
        return this;
    }

    public GitLabProjectJobsGetArtifactsDownloadFilterBuilder downloadMode(final GitLabProjectJobsGetArtifactsDownloadMode downloadMode) {
        this.downloadMode = downloadMode;
        return this;
    }

    public GitLabProjectJobsGetArtifactsDownloadFilter build() {
        return new GitLabProjectJobsGetArtifactsDownloadFilter(job, jobToken, searchRecentSuccessfulPipelines, downloadMode);
    }
}

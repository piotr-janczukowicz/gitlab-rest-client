package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsCallArtifactsRawFilterBuilder {

    private String job;
    private String jobToken;
    private Boolean searchRecentSuccessfulPipelines;

    private GitLabProjectJobsCallArtifactsRawFilterBuilder() {}

    public static GitLabProjectJobsCallArtifactsRawFilterBuilder builder() {
        return new GitLabProjectJobsCallArtifactsRawFilterBuilder();
    }

    public static GitLabProjectJobsCallArtifactsRawFilterBuilder builder(final GitLabProjectJobsCallArtifactsRawFilter from) {
        return new GitLabProjectJobsCallArtifactsRawFilterBuilder()
                .job(from.job())
                .jobToken(from.jobToken())
                .searchRecentSuccessfulPipelines(from.searchRecentSuccessfulPipelines());
    }

    public GitLabProjectJobsCallArtifactsRawFilterBuilder job(final String job) {
        this.job = job;
        return this;
    }

    public GitLabProjectJobsCallArtifactsRawFilterBuilder jobToken(final String jobToken) {
        this.jobToken = jobToken;
        return this;
    }

    public GitLabProjectJobsCallArtifactsRawFilterBuilder searchRecentSuccessfulPipelines(final Boolean searchRecentSuccessfulPipelines) {
        this.searchRecentSuccessfulPipelines = searchRecentSuccessfulPipelines;
        return this;
    }

    public GitLabProjectJobsCallArtifactsRawFilter build() {
        return new GitLabProjectJobsCallArtifactsRawFilter(job, jobToken, searchRecentSuccessfulPipelines);
    }
}

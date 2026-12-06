package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupStatisticsBuilder {

    private String storageSize;
    private String repositorySize;
    private String wikiSize;
    private String lfsObjectsSize;
    private String jobArtifactsSize;
    private String pipelineArtifactsSize;
    private String packagesSize;
    private String snippetsSize;
    private String uploadsSize;

    private GitLabGroupStatisticsBuilder() {}

    public static GitLabGroupStatisticsBuilder builder() {
        return new GitLabGroupStatisticsBuilder();
    }

    public static GitLabGroupStatisticsBuilder builder(final GitLabGroupStatistics from) {
        return new GitLabGroupStatisticsBuilder()
                .storageSize(from.storageSize())
                .repositorySize(from.repositorySize())
                .wikiSize(from.wikiSize())
                .lfsObjectsSize(from.lfsObjectsSize())
                .jobArtifactsSize(from.jobArtifactsSize())
                .pipelineArtifactsSize(from.pipelineArtifactsSize())
                .packagesSize(from.packagesSize())
                .snippetsSize(from.snippetsSize())
                .uploadsSize(from.uploadsSize());
    }

    public GitLabGroupStatisticsBuilder storageSize(final String storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder repositorySize(final String repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabGroupStatisticsBuilder wikiSize(final String wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder lfsObjectsSize(final String lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder jobArtifactsSize(final String jobArtifactsSize) {
        this.jobArtifactsSize = jobArtifactsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder pipelineArtifactsSize(final String pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder packagesSize(final String packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder snippetsSize(final String snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder uploadsSize(final String uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabGroupStatistics build() {
        return new GitLabGroupStatistics(storageSize, repositorySize, wikiSize, lfsObjectsSize, jobArtifactsSize, pipelineArtifactsSize, packagesSize, snippetsSize, uploadsSize);
    }
}

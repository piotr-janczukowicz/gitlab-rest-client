package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupStatisticsBuilder {

    private Long storageSize;
    private Long repositorySize;
    private Long wikiSize;
    private Long lfsObjectsSize;
    private Long jobArtifactsSize;
    private Long pipelineArtifactsSize;
    private Long packagesSize;
    private Long snippetsSize;
    private Long uploadsSize;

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

    public GitLabGroupStatisticsBuilder storageSize(final Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder repositorySize(final Long repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabGroupStatisticsBuilder wikiSize(final Long wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder lfsObjectsSize(final Long lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder jobArtifactsSize(final Long jobArtifactsSize) {
        this.jobArtifactsSize = jobArtifactsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder pipelineArtifactsSize(final Long pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder packagesSize(final Long packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder snippetsSize(final Long snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabGroupStatisticsBuilder uploadsSize(final Long uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabGroupStatistics build() {
        return new GitLabGroupStatistics(storageSize, repositorySize, wikiSize, lfsObjectsSize, jobArtifactsSize, pipelineArtifactsSize, packagesSize, snippetsSize, uploadsSize);
    }
}

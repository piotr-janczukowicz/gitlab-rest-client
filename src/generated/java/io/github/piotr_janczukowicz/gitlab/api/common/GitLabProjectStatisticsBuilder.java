package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectStatisticsBuilder {

    private Integer commitCount;
    private Long storageSize;
    private Long repositorySize;
    private Long wikiSize;
    private Long lfsObjectsSize;
    private Long jobArtifactsSize;
    private Long pipelineArtifactsSize;
    private Long packagesSize;
    private Long snippetsSize;
    private Long uploadsSize;
    private Long containerRegistrySize;

    private GitLabProjectStatisticsBuilder() {}

    public static GitLabProjectStatisticsBuilder builder() {
        return new GitLabProjectStatisticsBuilder();
    }

    public static GitLabProjectStatisticsBuilder builder(final GitLabProjectStatistics from) {
        return new GitLabProjectStatisticsBuilder()
                .commitCount(from.commitCount())
                .storageSize(from.storageSize())
                .repositorySize(from.repositorySize())
                .wikiSize(from.wikiSize())
                .lfsObjectsSize(from.lfsObjectsSize())
                .jobArtifactsSize(from.jobArtifactsSize())
                .pipelineArtifactsSize(from.pipelineArtifactsSize())
                .packagesSize(from.packagesSize())
                .snippetsSize(from.snippetsSize())
                .uploadsSize(from.uploadsSize())
                .containerRegistrySize(from.containerRegistrySize());
    }

    public GitLabProjectStatisticsBuilder commitCount(final Integer commitCount) {
        this.commitCount = commitCount;
        return this;
    }

    public GitLabProjectStatisticsBuilder storageSize(final Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder repositorySize(final Long repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabProjectStatisticsBuilder wikiSize(final Long wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder lfsObjectsSize(final Long lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder jobArtifactsSize(final Long jobArtifactsSize) {
        this.jobArtifactsSize = jobArtifactsSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder pipelineArtifactsSize(final Long pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder packagesSize(final Long packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder snippetsSize(final Long snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder uploadsSize(final Long uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabProjectStatisticsBuilder containerRegistrySize(final Long containerRegistrySize) {
        this.containerRegistrySize = containerRegistrySize;
        return this;
    }

    public GitLabProjectStatistics build() {
        return new GitLabProjectStatistics(commitCount, storageSize, repositorySize, wikiSize, lfsObjectsSize, jobArtifactsSize, pipelineArtifactsSize, packagesSize, snippetsSize, uploadsSize, containerRegistrySize);
    }
}

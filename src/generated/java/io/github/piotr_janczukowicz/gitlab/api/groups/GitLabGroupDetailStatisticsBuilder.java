package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDetailStatisticsBuilder {

    private Long storageSize;
    private Long repositorySize;
    private Long wikiSize;
    private Long lfsObjectsSize;
    private Long jobArtifactsSize;
    private Long pipelineArtifactsSize;
    private Long packagesSize;
    private Long snippetsSize;
    private Long uploadsSize;

    private GitLabGroupDetailStatisticsBuilder() {}

    public static GitLabGroupDetailStatisticsBuilder builder() {
        return new GitLabGroupDetailStatisticsBuilder();
    }

    public static GitLabGroupDetailStatisticsBuilder builder(final GitLabGroupDetailStatistics from) {
        return new GitLabGroupDetailStatisticsBuilder()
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

    public GitLabGroupDetailStatisticsBuilder storageSize(final Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder repositorySize(final Long repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder wikiSize(final Long wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder lfsObjectsSize(final Long lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder jobArtifactsSize(final Long jobArtifactsSize) {
        this.jobArtifactsSize = jobArtifactsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder pipelineArtifactsSize(final Long pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder packagesSize(final Long packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder snippetsSize(final Long snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder uploadsSize(final Long uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabGroupDetailStatistics build() {
        return new GitLabGroupDetailStatistics(storageSize, repositorySize, wikiSize, lfsObjectsSize, jobArtifactsSize, pipelineArtifactsSize, packagesSize, snippetsSize, uploadsSize);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDetailStatisticsBuilder {

    private String storageSize;
    private String repositorySize;
    private String wikiSize;
    private String lfsObjectsSize;
    private String jobArtifactsSize;
    private String pipelineArtifactsSize;
    private String packagesSize;
    private String snippetsSize;
    private String uploadsSize;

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

    public GitLabGroupDetailStatisticsBuilder storageSize(final String storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder repositorySize(final String repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder wikiSize(final String wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder lfsObjectsSize(final String lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder jobArtifactsSize(final String jobArtifactsSize) {
        this.jobArtifactsSize = jobArtifactsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder pipelineArtifactsSize(final String pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder packagesSize(final String packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder snippetsSize(final String snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabGroupDetailStatisticsBuilder uploadsSize(final String uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabGroupDetailStatistics build() {
        return new GitLabGroupDetailStatistics(storageSize, repositorySize, wikiSize, lfsObjectsSize, jobArtifactsSize, pipelineArtifactsSize, packagesSize, snippetsSize, uploadsSize);
    }
}

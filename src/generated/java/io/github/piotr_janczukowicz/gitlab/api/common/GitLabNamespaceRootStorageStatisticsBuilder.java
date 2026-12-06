package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceRootStorageStatisticsBuilder {

    private Long buildArtifactsSize;
    private Long containerRegistrySize;
    private Boolean containerRegistrySizeIsEstimated;
    private Long dependencyProxySize;
    private Long lfsObjectsSize;
    private Long packagesSize;
    private Long pipelineArtifactsSize;
    private Long repositorySize;
    private Long snippetsSize;
    private Long storageSize;
    private Long uploadsSize;
    private Long wikiSize;

    private GitLabNamespaceRootStorageStatisticsBuilder() {}

    public static GitLabNamespaceRootStorageStatisticsBuilder builder() {
        return new GitLabNamespaceRootStorageStatisticsBuilder();
    }

    public static GitLabNamespaceRootStorageStatisticsBuilder builder(final GitLabNamespaceRootStorageStatistics from) {
        return new GitLabNamespaceRootStorageStatisticsBuilder()
                .buildArtifactsSize(from.buildArtifactsSize())
                .containerRegistrySize(from.containerRegistrySize())
                .containerRegistrySizeIsEstimated(from.containerRegistrySizeIsEstimated())
                .dependencyProxySize(from.dependencyProxySize())
                .lfsObjectsSize(from.lfsObjectsSize())
                .packagesSize(from.packagesSize())
                .pipelineArtifactsSize(from.pipelineArtifactsSize())
                .repositorySize(from.repositorySize())
                .snippetsSize(from.snippetsSize())
                .storageSize(from.storageSize())
                .uploadsSize(from.uploadsSize())
                .wikiSize(from.wikiSize());
    }

    public GitLabNamespaceRootStorageStatisticsBuilder buildArtifactsSize(final Long buildArtifactsSize) {
        this.buildArtifactsSize = buildArtifactsSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder containerRegistrySize(final Long containerRegistrySize) {
        this.containerRegistrySize = containerRegistrySize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder containerRegistrySizeIsEstimated(final Boolean containerRegistrySizeIsEstimated) {
        this.containerRegistrySizeIsEstimated = containerRegistrySizeIsEstimated;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder dependencyProxySize(final Long dependencyProxySize) {
        this.dependencyProxySize = dependencyProxySize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder lfsObjectsSize(final Long lfsObjectsSize) {
        this.lfsObjectsSize = lfsObjectsSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder packagesSize(final Long packagesSize) {
        this.packagesSize = packagesSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder pipelineArtifactsSize(final Long pipelineArtifactsSize) {
        this.pipelineArtifactsSize = pipelineArtifactsSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder repositorySize(final Long repositorySize) {
        this.repositorySize = repositorySize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder snippetsSize(final Long snippetsSize) {
        this.snippetsSize = snippetsSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder storageSize(final Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder uploadsSize(final Long uploadsSize) {
        this.uploadsSize = uploadsSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatisticsBuilder wikiSize(final Long wikiSize) {
        this.wikiSize = wikiSize;
        return this;
    }

    public GitLabNamespaceRootStorageStatistics build() {
        return new GitLabNamespaceRootStorageStatistics(buildArtifactsSize, containerRegistrySize, containerRegistrySizeIsEstimated, dependencyProxySize, lfsObjectsSize, packagesSize, pipelineArtifactsSize, repositorySize, snippetsSize, storageSize, uploadsSize, wikiSize);
    }
}

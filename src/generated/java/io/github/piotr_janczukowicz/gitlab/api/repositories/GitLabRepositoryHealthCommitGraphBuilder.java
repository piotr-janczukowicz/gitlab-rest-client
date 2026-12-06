package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthCommitGraphBuilder {

    private Integer commitGraphChainLength;
    private Boolean hasBloomFilters;
    private Boolean hasGenerationData;
    private Boolean hasGenerationDataOverflow;

    private GitLabRepositoryHealthCommitGraphBuilder() {}

    public static GitLabRepositoryHealthCommitGraphBuilder builder() {
        return new GitLabRepositoryHealthCommitGraphBuilder();
    }

    public static GitLabRepositoryHealthCommitGraphBuilder builder(final GitLabRepositoryHealthCommitGraph from) {
        return new GitLabRepositoryHealthCommitGraphBuilder()
                .commitGraphChainLength(from.commitGraphChainLength())
                .hasBloomFilters(from.hasBloomFilters())
                .hasGenerationData(from.hasGenerationData())
                .hasGenerationDataOverflow(from.hasGenerationDataOverflow());
    }

    public GitLabRepositoryHealthCommitGraphBuilder commitGraphChainLength(final Integer commitGraphChainLength) {
        this.commitGraphChainLength = commitGraphChainLength;
        return this;
    }

    public GitLabRepositoryHealthCommitGraphBuilder hasBloomFilters(final Boolean hasBloomFilters) {
        this.hasBloomFilters = hasBloomFilters;
        return this;
    }

    public GitLabRepositoryHealthCommitGraphBuilder hasGenerationData(final Boolean hasGenerationData) {
        this.hasGenerationData = hasGenerationData;
        return this;
    }

    public GitLabRepositoryHealthCommitGraphBuilder hasGenerationDataOverflow(final Boolean hasGenerationDataOverflow) {
        this.hasGenerationDataOverflow = hasGenerationDataOverflow;
        return this;
    }

    public GitLabRepositoryHealthCommitGraph build() {
        return new GitLabRepositoryHealthCommitGraph(commitGraphChainLength, hasBloomFilters, hasGenerationData, hasGenerationDataOverflow);
    }
}

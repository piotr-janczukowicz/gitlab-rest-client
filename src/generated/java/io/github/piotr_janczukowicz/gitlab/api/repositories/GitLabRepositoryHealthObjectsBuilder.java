package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthObjectsBuilder {

    private Long size;
    private Long recentSize;
    private Long staleSize;
    private Long keepSize;
    private Integer packfileCount;
    private Integer reverseIndexCount;
    private Integer cruftCount;
    private Integer keepCount;
    private Integer looseObjectsCount;
    private Integer staleLooseObjectsCount;
    private Integer looseObjectsGarbageCount;

    private GitLabRepositoryHealthObjectsBuilder() {}

    public static GitLabRepositoryHealthObjectsBuilder builder() {
        return new GitLabRepositoryHealthObjectsBuilder();
    }

    public static GitLabRepositoryHealthObjectsBuilder builder(final GitLabRepositoryHealthObjects from) {
        return new GitLabRepositoryHealthObjectsBuilder()
                .size(from.size())
                .recentSize(from.recentSize())
                .staleSize(from.staleSize())
                .keepSize(from.keepSize())
                .packfileCount(from.packfileCount())
                .reverseIndexCount(from.reverseIndexCount())
                .cruftCount(from.cruftCount())
                .keepCount(from.keepCount())
                .looseObjectsCount(from.looseObjectsCount())
                .staleLooseObjectsCount(from.staleLooseObjectsCount())
                .looseObjectsGarbageCount(from.looseObjectsGarbageCount());
    }

    public GitLabRepositoryHealthObjectsBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder recentSize(final Long recentSize) {
        this.recentSize = recentSize;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder staleSize(final Long staleSize) {
        this.staleSize = staleSize;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder keepSize(final Long keepSize) {
        this.keepSize = keepSize;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder packfileCount(final Integer packfileCount) {
        this.packfileCount = packfileCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder reverseIndexCount(final Integer reverseIndexCount) {
        this.reverseIndexCount = reverseIndexCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder cruftCount(final Integer cruftCount) {
        this.cruftCount = cruftCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder keepCount(final Integer keepCount) {
        this.keepCount = keepCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder looseObjectsCount(final Integer looseObjectsCount) {
        this.looseObjectsCount = looseObjectsCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder staleLooseObjectsCount(final Integer staleLooseObjectsCount) {
        this.staleLooseObjectsCount = staleLooseObjectsCount;
        return this;
    }

    public GitLabRepositoryHealthObjectsBuilder looseObjectsGarbageCount(final Integer looseObjectsGarbageCount) {
        this.looseObjectsGarbageCount = looseObjectsGarbageCount;
        return this;
    }

    public GitLabRepositoryHealthObjects build() {
        return new GitLabRepositoryHealthObjects(size, recentSize, staleSize, keepSize, packfileCount, reverseIndexCount, cruftCount, keepCount, looseObjectsCount, staleLooseObjectsCount, looseObjectsGarbageCount);
    }
}

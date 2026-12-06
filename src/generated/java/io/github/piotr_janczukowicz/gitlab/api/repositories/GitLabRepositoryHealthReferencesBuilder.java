package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthReferencesBuilder {

    private Integer looseCount;
    private Long packedSize;
    private String referenceBackend;

    private GitLabRepositoryHealthReferencesBuilder() {}

    public static GitLabRepositoryHealthReferencesBuilder builder() {
        return new GitLabRepositoryHealthReferencesBuilder();
    }

    public static GitLabRepositoryHealthReferencesBuilder builder(final GitLabRepositoryHealthReferences from) {
        return new GitLabRepositoryHealthReferencesBuilder()
                .looseCount(from.looseCount())
                .packedSize(from.packedSize())
                .referenceBackend(from.referenceBackend());
    }

    public GitLabRepositoryHealthReferencesBuilder looseCount(final Integer looseCount) {
        this.looseCount = looseCount;
        return this;
    }

    public GitLabRepositoryHealthReferencesBuilder packedSize(final Long packedSize) {
        this.packedSize = packedSize;
        return this;
    }

    public GitLabRepositoryHealthReferencesBuilder referenceBackend(final String referenceBackend) {
        this.referenceBackend = referenceBackend;
        return this;
    }

    public GitLabRepositoryHealthReferences build() {
        return new GitLabRepositoryHealthReferences(looseCount, packedSize, referenceBackend);
    }
}

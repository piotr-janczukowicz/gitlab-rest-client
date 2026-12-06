package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthMultiPackIndexBuilder {

    private Integer packfileCount;
    private Integer version;

    private GitLabRepositoryHealthMultiPackIndexBuilder() {}

    public static GitLabRepositoryHealthMultiPackIndexBuilder builder() {
        return new GitLabRepositoryHealthMultiPackIndexBuilder();
    }

    public static GitLabRepositoryHealthMultiPackIndexBuilder builder(final GitLabRepositoryHealthMultiPackIndex from) {
        return new GitLabRepositoryHealthMultiPackIndexBuilder()
                .packfileCount(from.packfileCount())
                .version(from.version());
    }

    public GitLabRepositoryHealthMultiPackIndexBuilder packfileCount(final Integer packfileCount) {
        this.packfileCount = packfileCount;
        return this;
    }

    public GitLabRepositoryHealthMultiPackIndexBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabRepositoryHealthMultiPackIndex build() {
        return new GitLabRepositoryHealthMultiPackIndex(packfileCount, version);
    }
}

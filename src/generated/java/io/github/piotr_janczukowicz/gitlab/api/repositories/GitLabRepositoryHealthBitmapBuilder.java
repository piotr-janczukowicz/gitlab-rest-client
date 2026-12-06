package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthBitmapBuilder {

    private Boolean hasHashCache;
    private Boolean hasLookupTable;
    private Integer version;

    private GitLabRepositoryHealthBitmapBuilder() {}

    public static GitLabRepositoryHealthBitmapBuilder builder() {
        return new GitLabRepositoryHealthBitmapBuilder();
    }

    public static GitLabRepositoryHealthBitmapBuilder builder(final GitLabRepositoryHealthBitmap from) {
        return new GitLabRepositoryHealthBitmapBuilder()
                .hasHashCache(from.hasHashCache())
                .hasLookupTable(from.hasLookupTable())
                .version(from.version());
    }

    public GitLabRepositoryHealthBitmapBuilder hasHashCache(final Boolean hasHashCache) {
        this.hasHashCache = hasHashCache;
        return this;
    }

    public GitLabRepositoryHealthBitmapBuilder hasLookupTable(final Boolean hasLookupTable) {
        this.hasLookupTable = hasLookupTable;
        return this;
    }

    public GitLabRepositoryHealthBitmapBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabRepositoryHealthBitmap build() {
        return new GitLabRepositoryHealthBitmap(hasHashCache, hasLookupTable, version);
    }
}

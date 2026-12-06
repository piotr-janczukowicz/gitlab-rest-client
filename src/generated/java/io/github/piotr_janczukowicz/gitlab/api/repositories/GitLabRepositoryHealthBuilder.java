package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabRepositoryHealthBuilder {

    private Long size;
    private GitLabRepositoryHealthReferences references;
    private GitLabRepositoryHealthObjects objects;
    private GitLabRepositoryHealthCommitGraph commitGraph;
    private GitLabRepositoryHealthBitmap bitmap;
    private GitLabRepositoryHealthMultiPackIndex multiPackIndex;
    private GitLabRepositoryHealthBitmap multiPackIndexBitmap;
    private Map<String, Object> alternates;
    private Boolean isObjectPool;
    private GitLabRepositoryHealthLastFullRepack lastFullRepack;
    private Instant updatedAt;

    private GitLabRepositoryHealthBuilder() {}

    public static GitLabRepositoryHealthBuilder builder() {
        return new GitLabRepositoryHealthBuilder();
    }

    public static GitLabRepositoryHealthBuilder builder(final GitLabRepositoryHealth from) {
        return new GitLabRepositoryHealthBuilder()
                .size(from.size())
                .references(from.references())
                .objects(from.objects())
                .commitGraph(from.commitGraph())
                .bitmap(from.bitmap())
                .multiPackIndex(from.multiPackIndex())
                .multiPackIndexBitmap(from.multiPackIndexBitmap())
                .alternates(from.alternates())
                .isObjectPool(from.isObjectPool())
                .lastFullRepack(from.lastFullRepack())
                .updatedAt(from.updatedAt());
    }

    public GitLabRepositoryHealthBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabRepositoryHealthBuilder references(final GitLabRepositoryHealthReferences references) {
        this.references = references;
        return this;
    }

    public GitLabRepositoryHealthBuilder objects(final GitLabRepositoryHealthObjects objects) {
        this.objects = objects;
        return this;
    }

    public GitLabRepositoryHealthBuilder commitGraph(final GitLabRepositoryHealthCommitGraph commitGraph) {
        this.commitGraph = commitGraph;
        return this;
    }

    public GitLabRepositoryHealthBuilder bitmap(final GitLabRepositoryHealthBitmap bitmap) {
        this.bitmap = bitmap;
        return this;
    }

    public GitLabRepositoryHealthBuilder multiPackIndex(final GitLabRepositoryHealthMultiPackIndex multiPackIndex) {
        this.multiPackIndex = multiPackIndex;
        return this;
    }

    public GitLabRepositoryHealthBuilder multiPackIndexBitmap(final GitLabRepositoryHealthBitmap multiPackIndexBitmap) {
        this.multiPackIndexBitmap = multiPackIndexBitmap;
        return this;
    }

    public GitLabRepositoryHealthBuilder alternates(final Map<String, Object> alternates) {
        this.alternates = alternates;
        return this;
    }

    public GitLabRepositoryHealthBuilder isObjectPool(final Boolean isObjectPool) {
        this.isObjectPool = isObjectPool;
        return this;
    }

    public GitLabRepositoryHealthBuilder lastFullRepack(final GitLabRepositoryHealthLastFullRepack lastFullRepack) {
        this.lastFullRepack = lastFullRepack;
        return this;
    }

    public GitLabRepositoryHealthBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabRepositoryHealth build() {
        return new GitLabRepositoryHealth(size, references, objects, commitGraph, bitmap, multiPackIndex, multiPackIndexBitmap, alternates, isObjectPool, lastFullRepack, updatedAt);
    }
}

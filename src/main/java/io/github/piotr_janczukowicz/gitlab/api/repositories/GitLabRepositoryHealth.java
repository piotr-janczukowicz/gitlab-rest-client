package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRepositoryHealth(
        @Nullable Long size,
        @Nullable GitLabRepositoryHealthReferences references,
        @Nullable GitLabRepositoryHealthObjects objects,
        @Nullable GitLabRepositoryHealthCommitGraph commitGraph,
        @Nullable GitLabRepositoryHealthBitmap bitmap,
        @Nullable GitLabRepositoryHealthMultiPackIndex multiPackIndex,
        @Nullable GitLabRepositoryHealthBitmap multiPackIndexBitmap,

        @Nullable Map<String, Object> alternates,
        @Nullable Boolean isObjectPool,
        @Nullable GitLabRepositoryHealthLastFullRepack lastFullRepack,
        @Nullable Instant updatedAt) {}

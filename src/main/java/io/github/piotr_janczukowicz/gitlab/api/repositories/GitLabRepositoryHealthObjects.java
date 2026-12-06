package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRepositoryHealthObjects(
        @Nullable Long size,
        @Nullable Long recentSize,
        @Nullable Long staleSize,
        @Nullable Long keepSize,
        @Nullable Integer packfileCount,
        @Nullable Integer reverseIndexCount,
        @Nullable Integer cruftCount,
        @Nullable Integer keepCount,
        @Nullable Integer looseObjectsCount,
        @Nullable Integer staleLooseObjectsCount,
        @Nullable Integer looseObjectsGarbageCount) {}

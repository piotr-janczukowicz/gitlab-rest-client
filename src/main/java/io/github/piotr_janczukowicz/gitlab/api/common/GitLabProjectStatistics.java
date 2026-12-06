package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectStatistics(
        @Nullable Integer commitCount,
        @Nullable Long storageSize,
        @Nullable Long repositorySize,
        @Nullable Long wikiSize,
        @Nullable Long lfsObjectsSize,
        @Nullable Long jobArtifactsSize,
        @Nullable Long pipelineArtifactsSize,
        @Nullable Long packagesSize,
        @Nullable Long snippetsSize,
        @Nullable Long uploadsSize,
        @Nullable Long containerRegistrySize) {}

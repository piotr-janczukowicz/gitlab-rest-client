package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespaceRootStorageStatistics(
        @Nullable Long buildArtifactsSize,
        @Nullable Long containerRegistrySize,
        @Nullable Boolean containerRegistrySizeIsEstimated,
        @Nullable Long dependencyProxySize,
        @Nullable Long lfsObjectsSize,
        @Nullable Long packagesSize,
        @Nullable Long pipelineArtifactsSize,
        @Nullable Long repositorySize,
        @Nullable Long snippetsSize,
        @Nullable Long storageSize,
        @Nullable Long uploadsSize,
        @Nullable Long wikiSize) {}

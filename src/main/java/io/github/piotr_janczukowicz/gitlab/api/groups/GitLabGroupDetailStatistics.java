package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDetailStatistics(
        @Nullable Long storageSize,
        @Nullable Long repositorySize,
        @Nullable Long wikiSize,
        @Nullable Long lfsObjectsSize,
        @Nullable Long jobArtifactsSize,
        @Nullable Long pipelineArtifactsSize,
        @Nullable Long packagesSize,
        @Nullable Long snippetsSize,
        @Nullable Long uploadsSize) {}

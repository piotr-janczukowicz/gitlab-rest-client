package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDetailStatistics(
        @Nullable String storageSize,
        @Nullable String repositorySize,
        @Nullable String wikiSize,
        @Nullable String lfsObjectsSize,
        @Nullable String jobArtifactsSize,
        @Nullable String pipelineArtifactsSize,
        @Nullable String packagesSize,
        @Nullable String snippetsSize,
        @Nullable String uploadsSize) {}

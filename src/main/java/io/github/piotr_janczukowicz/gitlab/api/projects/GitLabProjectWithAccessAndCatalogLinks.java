package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWithAccessAndCatalogLinks(
        @Nullable String self,
        @Nullable String issues,
        @Nullable String mergeRequests,
        @Nullable String repoBranches,
        @Nullable String labels,
        @Nullable String events,
        @Nullable String members,
        @Nullable String clusterAgents) {}

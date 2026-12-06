package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetDependencyGroup(
        @JsonProperty("@id") @Nullable String atId,
        @JsonProperty("@type") @Nullable String atType,
        @JsonProperty("targetFramework") @Nullable String targetFramework,
        @Nullable List<GitLabNugetDependency> dependencies) {}

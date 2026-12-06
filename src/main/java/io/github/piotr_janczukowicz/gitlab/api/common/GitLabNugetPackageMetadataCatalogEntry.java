package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetPackageMetadataCatalogEntry(
        @JsonProperty("@id") @Nullable String atId,
        @JsonProperty("dependencyGroups") @Nullable List<GitLabNugetDependencyGroup> dependencyGroups,
        @Nullable String id,
        @Nullable String version,
        @Nullable String tags,
        @JsonProperty("packageContent") @Nullable String packageContent,
        @Nullable String authors,
        @Nullable String description,
        @Nullable String summary,
        @JsonProperty("projectUrl") @Nullable String projectUrl,
        @JsonProperty("licenseUrl") @Nullable String licenseUrl,
        @JsonProperty("iconUrl") @Nullable String iconUrl,

        @Nullable Instant published) {}

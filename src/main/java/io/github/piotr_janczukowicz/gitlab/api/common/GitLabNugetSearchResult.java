package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetSearchResult(
        @JsonProperty("@type") @Nullable String atType,
        @Nullable String id,
        @Nullable String title,
        @JsonProperty("totalDownloads") @Nullable Integer totalDownloads,
        @Nullable Boolean verified,
        @Nullable String version,
        @Nullable List<GitLabNugetSearchResultVersion> versions,
        @Nullable String tags,
        @Nullable String authors,
        @Nullable String description,
        @Nullable String summary,
        @JsonProperty("projectUrl") @Nullable String projectUrl,
        @JsonProperty("licenseUrl") @Nullable String licenseUrl,
        @JsonProperty("iconUrl") @Nullable String iconUrl) {}

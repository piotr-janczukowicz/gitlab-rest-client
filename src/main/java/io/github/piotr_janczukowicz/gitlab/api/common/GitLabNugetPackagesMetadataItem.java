package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNugetPackagesMetadataItem(
        @JsonProperty("@id") @Nullable String atId,
        @Nullable String lower,
        @Nullable String upper,
        @Nullable Integer count,
        @Nullable List<GitLabNugetPackageMetadata> items) {}

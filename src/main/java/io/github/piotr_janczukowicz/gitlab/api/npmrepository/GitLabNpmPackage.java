package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNpmPackage(
        @Nullable String name,

        @Nullable Map<String, Object> versions,
        @Nullable Map<String, Object> time,
        @JsonProperty("dist-tags") @Nullable Map<String, Object> distTags) {}

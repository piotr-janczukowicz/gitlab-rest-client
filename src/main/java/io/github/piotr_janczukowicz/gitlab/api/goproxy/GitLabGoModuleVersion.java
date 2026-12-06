package io.github.piotr_janczukowicz.gitlab.api.goproxy;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGoModuleVersion(
        @JsonProperty("Version") @Nullable String version,
        @JsonProperty("Time") @Nullable String time) {}

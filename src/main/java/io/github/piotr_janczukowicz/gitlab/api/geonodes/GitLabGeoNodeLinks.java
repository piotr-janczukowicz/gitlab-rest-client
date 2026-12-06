package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoNodeLinks(
        @Nullable String self,
        @Nullable String status,
        @Nullable String repair) {}
